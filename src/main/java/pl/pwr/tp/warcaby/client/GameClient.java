package pl.pwr.tp.warcaby.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

import pl.pwr.tp.warcaby.protocol.Protocol;

// Klient konsolowy. Jeden wątek czyta komunikaty z serwera i je wyświetla,
// a główny wątek czyta ruchy wpisywane przez gracza.
public class GameClient {
    private final Socket socket;
    private final PrintWriter out;
    private final BufferedReader in;
    private final BoardPrinter printer = new BoardPrinter();
    private String myColor = "";

    public GameClient(String host, int port) throws IOException {
        socket = new Socket(host, port);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public void start() {
        Thread listener = new Thread(this::listen);
        listener.setDaemon(true);
        listener.start();

        System.out.println("Wpisuj ruchy w formacie A3-B4, \"quit\" kończy grę.");
        Scanner console = new Scanner(System.in);
        while (!socket.isClosed() && console.hasNextLine()) {
            String line = console.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("quit")) {
                out.println(Protocol.QUIT);
                break;
            }
            out.println(Protocol.MOVE + " " + line);
        }
        close();
    }

    private void listen() {
        try {
            String line;
            while ((line = in.readLine()) != null) {
                handleMessage(line);
            }
        } catch (IOException e) {
            // Połączenie zamknięte.
        }
        System.out.println("Rozłączono z serwerem.");
        close();
        System.exit(0);
    }

    // Komunikat to nazwa i po spacji dane, np. "TURN WHITE".
    private void handleMessage(String line) {
        String[] parts = line.split(" ", 2);
        String command = parts[0];
        String data = parts.length > 1 ? parts[1] : "";

        switch (command) {
            case Protocol.WELCOME -> {
                myColor = data;
                System.out.println("Połączono. Grasz kolorem: " + myColor);
            }
            case Protocol.WAITING -> System.out.println("Czekam na drugiego gracza...");
            case Protocol.START -> System.out.println("Gra się zaczyna! (w = białe, b = czarne)");
            case Protocol.BOARD -> printer.print(data);
            case Protocol.TURN -> System.out.println(data.equals(myColor) ? "Twój ruch:" : "Ruch przeciwnika...");
            case Protocol.MOVED -> System.out.println("Wykonano ruch: " + data);
            case Protocol.ERROR -> System.out.println("Błąd: " + data);
            case Protocol.OPPONENT_LEFT -> System.out.println("Przeciwnik opuścił grę.");
            default -> System.out.println(line);
        }
    }

    private void close() {
        try {
            socket.close();
        } catch (IOException e) {
            // Nic więcej nie da się zrobić.
        }
    }

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 5000;
        new GameClient(host, port).start();
    }
}
