package pl.pwr.tp.warcaby.server;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import pl.pwr.tp.warcaby.game.Color;
import pl.pwr.tp.warcaby.protocol.Protocol;

// Serwer czeka na graczy i łączy ich w pary. Każda para gra w osobnym wątku,
// więc serwer od razu może przyjmować kolejnych graczy.
public class GameServer {
    public static final int DEFAULT_PORT = 5000;

    private final int port;

    public GameServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serwer warcabów działa na porcie " + port);
            while (true) {
                Socket white = serverSocket.accept();
                send(white, Protocol.WELCOME + " " + Color.WHITE);
                send(white, Protocol.WAITING);
                System.out.println("Gracz WHITE połączony, czekam na drugiego gracza");

                Socket black = serverSocket.accept();
                send(black, Protocol.WELCOME + " " + Color.BLACK);
                System.out.println("Gracz BLACK połączony, start gry");

                new Thread(new GameSession(white, black)).start();
            }
        }
    }

    private void send(Socket socket, String message) throws IOException {
        // Nie zamykamy writera, bo zamknąłby też gniazdo.
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println(message);
    }

    public static void main(String[] args) throws IOException {
        int port = DEFAULT_PORT;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        }
        new GameServer(port).start();
    }
}
