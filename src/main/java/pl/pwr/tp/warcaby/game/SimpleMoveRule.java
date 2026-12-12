package pl.pwr.tp.warcaby.game;

public class SimpleMoveRule implements MoveRule {

    @Override
    public boolean canApply(Board board, Color player, Move move) {
        if (!board.isInside(move.fromColumn(), move.fromRow()) || !board.isInside(move.toColumn(), move.toRow())) {
            return false;
        }
        Piece piece = board.getField(move.fromColumn(), move.fromRow()).getPiece();
        if (piece == null || piece.getColor() != player) {
            return false;
        }
        if (!board.getField(move.toColumn(), move.toRow()).isEmpty()) {
            return false;
        }
        int forward;
        if (player == Color.WHITE) {
            forward = 1;
        } else {
            forward = -1;
        }
        int columnStep = Math.abs(move.toColumn() - move.fromColumn());
        int rowStep = move.toRow() - move.fromRow();
        return columnStep == 1 && rowStep == forward;
    }

    @Override
    public void apply(Board board, Move move) {
        board.movePiece(move);
    }
}