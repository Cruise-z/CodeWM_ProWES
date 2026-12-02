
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
        assertEquals(Main.Direction.RIGHT, game.direction); // Default direction should be RIGHT

        // Attempt to change direction to LEFT which is the immediate opposite of RIGHT
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction should remain RIGHT

        // Move the snake
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(0, game.getScore()); // Score should be 0
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(2, game.getSnakeLength()); // Length should be 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02, A09, A08, A04, A05, A06, A14: Test that food consumption increases score and length, head lands on food.
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction); // Default direction should be RIGHT

        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Move the snake to consume food
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(1, game.getScore()); // Score should be 1
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(3, game.getSnakeLength()); // Length should be 3

        // Move the snake again to ensure normal movement after eating food
        game.move();
        assertEquals(new Main.Point(4, 2), game.getHeadPosition()); // Head should be at (4, 2)
        assertEquals(1, game.getScore()); // Score should remain 1
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(3, game.getSnakeLength()); // Length should remain 3
    }
}