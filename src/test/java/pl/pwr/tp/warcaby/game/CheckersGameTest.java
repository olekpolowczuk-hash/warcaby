package pl.pwr.tp.warcaby.game;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class CheckersGameTest {
    private CheckersGame game;

    @Before
    public void setUp() {
        game = new CheckersGame();
    }

    @Test
    public void whiteStarts() {
        assertEquals(Color.WHITE, game.getCurrentPlayer());
    }

    @Test
    public void goodMoveChangesTurn() {
        MoveResult result = game.move(Color.WHITE, new Move(0, 2, 1, 3));

        assertEquals(MoveResult.OK, result);
        assertEquals(Color.BLACK, game.getCurrentPlayer());
    }

    @Test
    public void blackCannotMoveInWhiteTurn() {
        MoveResult result = game.move(Color.BLACK, new Move(1, 5, 0, 4));

        assertEquals(MoveResult.NOT_YOUR_TURN, result);
        assertEquals(Color.WHITE, game.getCurrentPlayer());
    }

    @Test
    public void illegalMoveDoesNotChangeTurn() {
        MoveResult result = game.move(Color.WHITE, new Move(0, 2, 0, 3));

        assertEquals(MoveResult.ILLEGAL_MOVE, result);
        assertEquals(Color.WHITE, game.getCurrentPlayer());
    }
}