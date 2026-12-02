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
        // No exception should be thrown and no external IO or System.exit
        // The entry point should return normally without side effects
        Main.main(new String[]{});
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored as it's opposite to initial RIGHT
        snakeGame.move(); // Moves RIGHT from (2,2) to (3,2)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Moves RIGHT from (2,2) to (3,2) and consumes food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // (2,2) to (3,2)
        snakeGame.move(); // (3,2) to (4,2)
        snakeGame.move(); // (4,2) to (5,2) which is out of bounds
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // Length doesn't increase after game over
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // (2,2) to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // (3,2) to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // (3,3) to (2,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // (2,3) to (2,2) which collides with the tail
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // Length doesn't increase after game over
    }
}