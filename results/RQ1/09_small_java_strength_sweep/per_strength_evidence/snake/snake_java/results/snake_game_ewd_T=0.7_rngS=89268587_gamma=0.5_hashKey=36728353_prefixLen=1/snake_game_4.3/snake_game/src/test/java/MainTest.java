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
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, direction stays RIGHT
        snakeGame.move(); // Move to (1, 0)
        assertEquals(new Main.Point(1, 0), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.setFoodPosition(3, 0);
        snakeGame.move(); // Move to (3, 0) and consume food
        snakeGame.move(); // Move to (4, 0)
        assertEquals(new Main.Point(4, 0), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (5, 0) and collide with the wall
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(2, snakeGame.getHeadPosition().x);
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (1, -1), out of bounds
        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (2, -1), out of bounds
        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (1, -1), out of bounds
        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (0, -1), out of bounds
        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (0, -2), out of bounds
        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, -2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (2, -2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, -2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, -2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (0, -2) and collide with the body
        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getSnakeLength());
        assertEquals(3, snakeGame.getHeadPosition().x);
    }
}