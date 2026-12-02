import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The entrypoint method does not throw exceptions and returns normally
        Main.main(new String[]{});
        // No need to assert anything here as the method is expected to return normally without side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Immediate reversal should be ignored
        snakeGame.move(); // Move in the current direction (RIGHT)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(0, snakeGame.getScore()); // Score should remain 0
        assertFalse(snakeGame.isGameOver()); // Game should not be over
        assertEquals(2, snakeGame.getSnakeLength()); // Snake length should remain 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move into the food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(1, snakeGame.getScore()); // Score should be 1
        assertEquals(3, snakeGame.getSnakeLength()); // Snake length should be 3
        assertFalse(snakeGame.isGameOver()); // Game should not be over
    }
}