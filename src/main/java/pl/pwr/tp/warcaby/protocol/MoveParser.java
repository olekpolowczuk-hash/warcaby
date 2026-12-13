package pl.pwr.tp.warcaby.protocol;
 
import pl.pwr.tp.warcaby.game.Board;
import pl.pwr.tp.warcaby.game.Move;
 
// Zamienia tekst "A3-B4" na Move i z powrotem. A = kolumna 0, 1 = wiersz 0.
public final class MoveParser {
 
    private MoveParser() {
    }
 
    public static Move parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Ruch nie może być pusty");
        }
        String[] parts = text.trim().toUpperCase().split("-");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Niepoprawny format ruchu: " + text + " (oczekiwano np. A3-B4)");
        }
        int[] from = parseField(parts[0].trim(), text);
        int[] to = parseField(parts[1].trim(), text);
        return new Move(from[0], from[1], to[0], to[1]);
    }
 
    public static String format(Move move) {
        return formatField(move.fromColumn(), move.fromRow()) + "-" + formatField(move.toColumn(), move.toRow());
    }
 
    // "B4" -> {1, 3}
    private static int[] parseField(String field, String originalText) {
        if (field.length() != 2) {
            throw new IllegalArgumentException("Niepoprawne pole \"" + field + "\" w ruchu: " + originalText);
        }
        int column = field.charAt(0) - 'A';
        int row = field.charAt(1) - '1';
        if (column < 0 || column >= Board.SIZE || row < 0 || row >= Board.SIZE) {
            throw new IllegalArgumentException("Pole \"" + field + "\" jest poza planszą w ruchu: " + originalText);
        }
        return new int[] {column, row};
    }
 
    private static String formatField(int column, int row) {
        return "" + (char) ('A' + column) + (char) ('1' + row);
    }
}
 