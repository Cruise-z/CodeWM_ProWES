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
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, since current direction is RIGHT
        snakeGame.move(); // Move to (3, 2)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (3, 2) and eat food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        for (int i = 0; i < 3; i++) {
            snakeGame.move(); // Move to (4, 2)
        }
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (5, 2) and collide with the wall

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3, 3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 2) and collide with the body

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testReset() {
        snakeGame.move(); // Move to (3, 2)
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (4, 2), eat food, score = 1, length = 3
        snakeGame.reset();

        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertNull(snakeGame.getHeadPosition()); // Body deque is empty after reset
    }
}