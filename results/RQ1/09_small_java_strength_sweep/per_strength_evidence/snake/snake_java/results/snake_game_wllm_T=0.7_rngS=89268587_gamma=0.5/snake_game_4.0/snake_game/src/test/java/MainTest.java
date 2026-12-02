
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

        // Trying to set direction to opposite of the current should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move should be in the current direction (RIGHT)
        game.move();
        assertEquals(game.getHeadPosition().x, 2); // Initial head was at (2,2), moving right puts head at (2,2)
        assertEquals(game.getHeadPosition().y, 2);

        // Move again should be in the current direction (RIGHT)
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 3); // Head now at (3,2)
        assertEquals(game.getHeadPosition().y, 2);

        assertEquals(game.getScore(), 0);
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 2);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Move right into food position (2,2 -> 3,2)
        game.move();
        assertEquals(game.getHeadPosition().x, 3); // Head now at (3,2)
        assertEquals(game.getHeadPosition().y, 2);

        assertEquals(game.getScore(), 1); // Score incremented by 1 for consuming food
        assertTrue(game.getFoodPosition() == null || !game.getFoodPosition().equals(new Main.Point(3, 2)));
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 3); // Length increased by 1 for consuming food
    }
}