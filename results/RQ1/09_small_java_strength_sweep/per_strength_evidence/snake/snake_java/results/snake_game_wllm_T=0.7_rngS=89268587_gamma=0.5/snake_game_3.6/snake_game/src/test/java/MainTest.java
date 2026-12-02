
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call the main method which should run without exceptions or side effects
        Main.main(new String[]{});  
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Setup: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition()); // Head starts at (2, 2)
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction starts as RIGHT

        // Action: Attempt to change direction to LEFT which should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction remains RIGHT

        // Action: Move the snake
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moves to (3, 2)
        assertEquals(0, game.getScore()); // Score unchanged
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(2, game.getSnakeLength()); // Length unchanged
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Setup: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition()); // Head starts at (2, 2)
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction starts as RIGHT

        // Setup: Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Action: Move the snake to consume food
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moves to food at (3, 2)
        assertEquals(1, game.getScore()); // Score incremented
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(3, game.getSnakeLength()); // Length increased
    }
}