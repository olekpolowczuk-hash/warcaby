package pl.pwr.tp.warcaby.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import pl.pwr.tp.warcaby.game.Board;
import pl.pwr.tp.warcaby.game.CheckersGame;
import pl.pwr.tp.warcaby.game.Color;
import pl.pwr.tp.warcaby.game.Game;
import pl.pwr.tp.warcaby.game.Move;
import pl.pwr.tp.warcaby.game.MoveResult;
import pl.pwr.tp.warcaby.game.Piece;
import pl.pwr.tp.warcaby.protocol.MoveParser;
import pl.pwr.tp.warcaby.protocol.Protocol;

// Jedna partia na serwerze: dwóch graczy i jedna gra Bolka.
// Każdy gracz ma własny wątek, który czyta jego komunikaty.
public class GameSession implements Runnable {
    private final Game game = new CheckersGame();
    private final Socket whiteSocket;
    private final Socket blackSocket;
    private final PrintWriter whiteOut;
    private final PrintWriter blackOut;
    private boolean finished = false;

    public GameSession(Socket whiteSocket, Socket blackSocket) throws IOException {
        this.whiteSocket = whiteSocket;
        this.blackSocket = blackSocket;
        this.whiteOut = new PrintWriter(whiteSocket.getOutputStream(), true);
        this.blackOut = new PrintWriter(blackSocket.getOutputStream(), true);
    }

    @Override
    public void run() {
        sendToBoth(Protocol.START);
        sendState();
        new Thread(() -> listen(Color.WHITE, whiteSocket)).start();
        new Thread(() -> listen(Color.BLACK, blackSocket)).start();
    }

    private void listen(Color player, Socket socket) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String line;
            while ((line = in.readLine()) != null) {
                handleMessage(player, line.trim());
            }
        } catch (IOException e) {
            // Zerwane połączenie traktujemy jak wyjście z gry.
        }
        playerLeft(player);
    }

    // synchronized: oba wątki nie mogą naraz zmieniać stanu gry.
    private synchronized void handleMessage(Color player, String line) {
        if (finished) {
            return;
        }
        if (line.equals(Protocol.QUIT)) {
            playerLeft(player);
            return;
        }
        if (!line.startsWith(Protocol.MOVE + " ")) {
            outFor(player).println(Protocol.ERROR + " Nieznana komenda: " + line);
            return;
        }

        Move move;
        try {
            move = MoveParser.parse(line.substring(Protocol.MOVE.length() + 1));
        } catch (IllegalArgumentException e) {
            outFor(player).println(Protocol.ERROR + " " + e.getMessage());
            return;
        }

        MoveResult result = game.move(player, move);
        if (result == MoveResult.OK) {
            sendToBoth(Protocol.MOVED + " " + player + " " + MoveParser.format(move));
            sendState();
        } else if (result == MoveResult.NOT_YOUR_TURN) {
            outFor(player).println(Protocol.ERROR + " Teraz nie twój ruch");
        } else {
            outFor(player).println(Protocol.ERROR + " Niedozwolony ruch");
        }
    }

    private synchronized void playerLeft(Color player) {
        if (finished) {
            return;
        }
        finished = true;
        Color opponent = (player == Color.WHITE) ? Color.BLACK : Color.WHITE;
        outFor(opponent).println(Protocol.OPPONENT_LEFT);
        closeQuietly(whiteSocket);
        closeQuietly(blackSocket);
    }

    private void sendState() {
        sendToBoth(Protocol.BOARD + " " + encodeBoard());
        sendToBoth(Protocol.TURN + " " + game.getCurrentPlayer());
    }

    // 64 znaki, pole (kolumna, wiersz) pod indeksem wiersz * 8 + kolumna.
    private String encodeBoard() {
        StringBuilder state = new StringBuilder();
        for (int row = 0; row < Board.SIZE; row++) {
            for (int column = 0; column < Board.SIZE; column++) {
                Piece piece = game.getPiece(column, row);
                if (piece == null) {
                    state.append(Protocol.EMPTY_FIELD);
                } else if (piece.getColor() == Color.WHITE) {
                    state.append(Protocol.WHITE_PIECE);
                } else {
                    state.append(Protocol.BLACK_PIECE);
                }
            }
        }
        return state.toString();
    }

    private void sendToBoth(String message) {
        whiteOut.println(message);
        blackOut.println(message);
    }

    private PrintWriter outFor(Color player) {
        return (player == Color.WHITE) ? whiteOut : blackOut;
    }

    private void closeQuietly(Socket socket) {
        try {
            socket.close();
        } catch (IOException e) {
            // Gniazdo i tak już nieużywane.
        }
    }
}
