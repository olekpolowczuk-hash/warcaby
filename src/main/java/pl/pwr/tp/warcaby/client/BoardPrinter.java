package pl.pwr.tp.warcaby.client;

import pl.pwr.tp.warcaby.game.Board;

// Rysuje w konsoli planszę z komunikatu BOARD (64 znaki: '.', 'w', 'b').
// Znak dla pola (kolumna, wiersz) leży w tekście pod indeksem wiersz * 8 + kolumna.
public class BoardPrinter {

    public String draw(String boardState) {
        if (boardState == null || boardState.length() != Board.SIZE * Board.SIZE) {
            throw new IllegalArgumentException("Plansza musi mieć 64 znaki");
        }
        StringBuilder result = new StringBuilder();
        result.append(columnLabels());
        // Wiersz 8 na górze, żeby białe (wiersze 1-3) były na dole ekranu.
        for (int row = Board.SIZE - 1; row >= 0; row--) {
            result.append(row + 1).append(' ');
            for (int column = 0; column < Board.SIZE; column++) {
                result.append(' ').append(boardState.charAt(row * Board.SIZE + column));
            }
            result.append("  ").append(row + 1).append('\n');
        }
        result.append(columnLabels());
        return result.toString();
    }

    public void print(String boardState) {
        System.out.print(draw(boardState));
    }

    private String columnLabels() {
        StringBuilder labels = new StringBuilder("  ");
        for (int column = 0; column < Board.SIZE; column++) {
            labels.append(' ').append((char) ('A' + column));
        }
        return labels.append('\n').toString();
    }
}
