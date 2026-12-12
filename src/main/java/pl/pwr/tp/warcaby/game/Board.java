package pl.pwr.tp.warcaby.game;

public class Board {
    public static final int SIZE = 8;

    private final Field[][] fields = new Field[SIZE][SIZE];

    public Board() {
        for (int column = 0; column < SIZE; column++) {
            for (int row = 0; row < SIZE; row++) {
                Field field = new Field(column, row);
                if (field.isDark() && row < 3) {
                    field.setPiece(new Piece(Color.WHITE));
                } else if (field.isDark() && row >= SIZE - 3) {
                    field.setPiece(new Piece(Color.BLACK));
                }
                fields[column][row] = field;
            }
        }
    }

    public boolean isInside(int column, int row) {
        return column >= 0 && column < SIZE && row >= 0 && row < SIZE;
    }

    public Field getField(int column, int row) {
        return fields[column][row];
    }

    public void movePiece(Move move) {
        Field from = getField(move.fromColumn(), move.fromRow());
        Field to = getField(move.toColumn(), move.toRow());
        to.setPiece(from.getPiece());
        from.removePiece();
    }
}