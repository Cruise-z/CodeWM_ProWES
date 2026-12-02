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
        // The entrypoint method does not throw exceptions and returns without external IO or modifying global state.
        Main.main(new String[]{});
        assertTrue(true); // Placeholder to indicate normal execution without errors
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored because it's opposite to initial RIGHT
        snakeGame.move(); // Move to (3, 2) on a 5x5 grid
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3, 2)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (4, 1)
        snakeGame.move(); // Move to (4, 2) and consume food
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (4, 0) again, now out of bounds
        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // Subsequent moves do nothing
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 4)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (1, 4)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (1, 3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (0, 3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (0, 4)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 4), collides with body
        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // Subsequent moves do nothing
    }
}