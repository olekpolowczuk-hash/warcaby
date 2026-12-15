package pl.pwr.tp.warcaby.protocol;

// Nazwy komunikatów wysyłanych między klientem a serwerem.
// Każdy komunikat to jedna linia tekstu: NAZWA, a po spacji ewentualne dane, np. "MOVE A3-B4".
public final class Protocol {

    private Protocol() {
    }

    // Klient -> serwer
    public static final String MOVE = "MOVE";            // MOVE A3-B4
    public static final String QUIT = "QUIT";            // gracz się poddaje / wychodzi

    // Serwer -> klient
    public static final String WELCOME = "WELCOME";      // WELCOME WHITE - przydzielony kolor
    public static final String WAITING = "WAITING";      // czekamy na drugiego gracza
    public static final String START = "START";          // obaj gracze są, gra rusza
    public static final String BOARD = "BOARD";          // BOARD <64 znaki> - stan planszy
    public static final String TURN = "TURN";            // TURN BLACK - czyj teraz ruch
    public static final String MOVED = "MOVED";          // MOVED WHITE A3-B4 - ktoś wykonał ruch
    public static final String ERROR = "ERROR";          // ERROR <opis> - ruch odrzucony
    public static final String OPPONENT_LEFT = "OPPONENT_LEFT";

    public static final char EMPTY_FIELD = '.';
    public static final char WHITE_PIECE = 'w';
    public static final char BLACK_PIECE = 'b';
}
