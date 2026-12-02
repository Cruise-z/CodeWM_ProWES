import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // No exception should be thrown and no external IO or System.exit should occur
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions", e);
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction is RIGHT, head at (2, 2)
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction is RIGHT, head at (2, 2)
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (3, 2) and consume food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Initial state: direction is RIGHT, head at (2, 2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2)
        snakeGame.move(); // Move to (5, 2) - out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }

    @Test
    public void testSelfCollision() {
        // Initial state: direction is RIGHT, head at (2, 2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3, 3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 2) - self collision

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }

    @Test
    public void testReset() {
        // Initial state: direction is RIGHT, head at (2, 2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move to (4, 2) and consume food

        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertNull(snakeGame.food);
    }
}