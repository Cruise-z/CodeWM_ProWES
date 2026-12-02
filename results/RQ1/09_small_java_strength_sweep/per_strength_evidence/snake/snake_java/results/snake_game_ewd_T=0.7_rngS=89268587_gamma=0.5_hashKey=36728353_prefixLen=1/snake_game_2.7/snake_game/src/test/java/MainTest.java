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
        // No specific assertion needed as we just ensure it runs without error
        Main.main(new String[]{});
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
        snakeGame.move(); // Move right from initial position (2,2) to (3,2)
        
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move right from initial position (2,2) to (3,2) and consume food
        
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.move(); // Move to (4,2)
        snakeGame.move(); // Move to (5,2) - Out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2,2) - Self collision

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }
}