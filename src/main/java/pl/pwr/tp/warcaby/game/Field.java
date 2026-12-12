package pl.pwr.tp.warcaby.game;

public class Field {
    private final int column;
    private final int row;
    private Piece piece;

    public Field(int column, int row) {
        this.column = column;
        this.row = row;
    }

    public boolean isDark() {
        return (column + row) % 2 == 0;
    }

    public boolean isEmpty() {
        return piece == null;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public void removePiece() {
        piece = null;
    }
}