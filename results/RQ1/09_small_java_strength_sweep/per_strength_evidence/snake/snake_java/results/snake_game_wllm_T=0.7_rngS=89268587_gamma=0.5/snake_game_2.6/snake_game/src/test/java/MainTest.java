
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01: Test that Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        // No assertions needed as the method should simply execute without exceptions or side effects.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02, A07, A08, A04, A05, A06, A14: Test that immediate reversal direction is ignored, movement proceeds correctly.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction); // Default direction
        assertEquals(2, game.getSnakeLength()); // Initial length
        assertFalse(game.isGameOver());

        // Trying to set opposite direction should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction unchanged

        // Move should proceed in RIGHT direction
        game.move();
        Main.Point expectedHead = new Main.Point(3, 2); // Head should move to (3, 2)
        assertEquals(expectedHead, game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02, A09, A08, A04, A05, A06, A14: Test that food is consumed and score/length increases.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction); // Default direction
        assertEquals(2, game.getSnakeLength()); // Initial length
        assertFalse(game.isGameOver());

        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Move should consume food at (3, 2)
        game.move();
        Main.Point expectedHead = new Main.Point(3, 2); // Head should be at (3, 2)
        assertEquals(expectedHead, game.getHeadPosition());
        assertEquals(1, game.getScore()); // Score incremented
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // Length increased
    }
}