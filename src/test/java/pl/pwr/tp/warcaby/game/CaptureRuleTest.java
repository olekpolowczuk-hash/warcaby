package pl.pwr.tp.warcaby.game;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class CaptureRuleTest {
    private Board board;
    private CaptureRule rule;

    @Before
    public void setUp() {
        board = new Board();
        rule = new CaptureRule();
    }

    @Test
    public void captureForwardRemovesOpponentPiece() {
        board.getField(3, 3).setPiece(new Piece(Color.BLACK));
        Move move = new Move(2, 2, 4, 4);

        assertTrue(rule.canApply(board, Color.WHITE, move));
        rule.apply(board, move);

        assertTrue(board.getField(2, 2).isEmpty());
        assertTrue(board.getField(3, 3).isEmpty());
        assertEquals(Color.WHITE, board.getField(4, 4).getPiece().getColor());
    }

    @Test
    public void captureBackwardIsAllowed() {
        board.getField(4, 4).setPiece(new Piece(Color.WHITE));
        board.getField(3, 3).setPiece(new Piece(Color.BLACK));
        board.getField(2, 2).removePiece();

        assertTrue(rule.canApply(board, Color.WHITE, new Move(4, 4, 2, 2)));
    }

    @Test
    public void cannotCaptureOwnPiece() {
        board.getField(3, 3).setPiece(new Piece(Color.WHITE));

        assertFalse(rule.canApply(board, Color.WHITE, new Move(2, 2, 4, 4)));
    }

    @Test
    public void cannotJumpOverEmptyField() {
        assertFalse(rule.canApply(board, Color.WHITE, new Move(2, 2, 4, 4)));
    }
}