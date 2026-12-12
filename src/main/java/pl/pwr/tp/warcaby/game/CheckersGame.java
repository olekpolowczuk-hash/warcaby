package pl.pwr.tp.warcaby.game;

import java.util.ArrayList;
import java.util.List;

public class CheckersGame implements Game {
    private final Board board;
    private final List<MoveRule> rules;
    private Color currentPlayer;

    public CheckersGame() {
        board = new Board();
        rules = new ArrayList<>();
        rules.add(new SimpleMoveRule());
        rules.add(new CaptureRule());
        currentPlayer = Color.WHITE;
    }

    @Override
    public MoveResult move(Color player, Move move) {
        if (player != currentPlayer) {
            return MoveResult.NOT_YOUR_TURN;
        }
        for (MoveRule rule : rules) {
            if (rule.canApply(board, player, move)) {
                rule.apply(board, move);
                switchPlayer();
                return MoveResult.OK;
            }
        }
        return MoveResult.ILLEGAL_MOVE;
    }

    @Override
    public Color getCurrentPlayer() {
        return currentPlayer;
    }

    @Override
    public Piece getPiece(int column, int row) {
        return board.getField(column, row).getPiece();
    }

    private void switchPlayer() {
        if (currentPlayer == Color.WHITE) {
            currentPlayer = Color.BLACK;
        } else {
            currentPlayer = Color.WHITE;
        }
    }
}