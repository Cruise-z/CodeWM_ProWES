
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01: Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        // Since Main.main does not return anything or affect any external state, we simply invoke it here.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02, A07, A08, A04, A05, A06, A14: Testing direction reversal and movement.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial direction is RIGHT by default.
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Trying to change direction to LEFT which is the immediate opposite of RIGHT.
        game.changeDirection(Main.Direction.LEFT);
        // Direction should remain RIGHT.
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Move the snake in RIGHT direction.
        game.move();
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02, A09, A08, A04, A05, A06, A14: Testing food consumption and growth.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food at (3, 2).
        game.setFoodPosition(3, 2);

        // Move the snake in RIGHT direction, it should consume food at (3, 2).
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Move the snake in RIGHT direction to consume food.
        game.move();
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}