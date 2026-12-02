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

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (3, 2) and consume food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (5, 2) and hit the wall

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, 1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 1)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (2, 2) and hit itself

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }
}