package pl.pwr.tp.warcaby.game;

public class CaptureRule implements MoveRule {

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
        int columnStep = Math.abs(move.toColumn() - move.fromColumn());
        int rowStep = Math.abs(move.toRow() - move.fromRow());
        if (columnStep != 2 || rowStep != 2) {
            return false;
        }
        Piece captured = getCapturedField(board, move).getPiece();
        if (captured == null || captured.getColor() == player) {
            return false;
        }
        return true;
    }

    @Override
    public void apply(Board board, Move move) {
        getCapturedField(board, move).removePiece();
        board.movePiece(move);
    }

    private Field getCapturedField(Board board, Move move) {
        int middleColumn = (move.fromColumn() + move.toColumn()) / 2;
        int middleRow = (move.fromRow() + move.toRow()) / 2;
        return board.getField(middleColumn, middleRow);
    }
}