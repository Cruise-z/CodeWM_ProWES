import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[]{});
        // No exception is expected, and no external IO or state change is expected.
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Immediate reversal ignored, stays RIGHT.
        snakeGame.move(); // Move to (3, 2).

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3, 2).
        snakeGame.move(); // Move to (3, 2) and consume food.

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2).
        snakeGame.move(); // Move to (4, 2).
        snakeGame.move(); // Move to (5, 2) - out of bounds.

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // No effect after game over.
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2).
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, 1).
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 1).
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 0).
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 0).
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, 0).
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (4, 1).

        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (5, 1) - out of bounds.

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // No effect after game over.
    }

    @Test
    public void testInvalidFoodPosition() {
        Exception exception1 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(5, 5));
        Exception exception2 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, 2));

        assertEquals("Food position is out of bounds.", exception1.getMessage());
        assertEquals("Food cannot overlap snake body segment.", exception2.getMessage());
    }
}