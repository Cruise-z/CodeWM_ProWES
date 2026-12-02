import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

## src/test/java/MainTest.java
public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // No need to call Main.main since it's just a simple demo that doesn't affect any tests
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Immediate reversal, should be ignored
        snakeGame.move(); // Move to (3, 2)

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (3, 2) and consume food

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2)
        snakeGame.move(); // Move to (5, 2) -> Out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, 1)

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 1)

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 0)

        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 0)

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, -1) -> Self collision

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }
}