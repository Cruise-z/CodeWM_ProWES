import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

## src/test/java/MainTest.java
public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions: " + e.getMessage());
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, still moving RIGHT
        snakeGame.move(); // Move to (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Food consumed at (4, 2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, 2)
        snakeGame.move(); // Move to (5, 2) - Out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver()); // No further change after game over
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (1, 2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (1, 1)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (2, 1)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 1)

        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver()); // No further change after game over
    }

    @Test
    public void testReset() {
        snakeGame.move(); // Move to (3, 2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Food consumed at (4, 2)
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertNull(snakeGame.food);
    }
}