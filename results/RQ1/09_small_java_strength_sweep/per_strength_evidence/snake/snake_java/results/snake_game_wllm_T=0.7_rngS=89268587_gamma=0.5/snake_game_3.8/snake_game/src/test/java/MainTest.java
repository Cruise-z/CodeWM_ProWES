
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No exception should be thrown, and the method should return without side effects
        Main.main(new String[]{});
        // Since there's no output or side effect to verify, we simply check for normal execution
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Attempt to change direction to the immediate opposite
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move the snake and check the new head position and game state
        game.move();
        assertEquals(game.getHeadPosition().x, 3); // Head moves to the right (default direction)
        assertEquals(game.getHeadPosition().y, 2);
        assertEquals(game.getScore(), 0);
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 2);

        // Check that moving doesn't affect game state other than head position and score
        assertEquals(game.getFoodPosition(), null);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Move the snake to consume food
        game.move();
        assertEquals(game.getHeadPosition().x, 3); // Head moves to the right (default direction)
        assertEquals(game.getHeadPosition().y, 2); // Head lands on food
        assertEquals(game.getFoodPosition(), null); // Food is consumed
        assertEquals(game.getScore(), 1); // Score incremented
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 3); // Length increased
    }
}