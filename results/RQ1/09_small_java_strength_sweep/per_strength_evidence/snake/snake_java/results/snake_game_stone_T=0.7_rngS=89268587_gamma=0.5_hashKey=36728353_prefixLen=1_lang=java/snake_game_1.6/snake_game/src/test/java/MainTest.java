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
        snakeGame.changeDirection(Main.Direction.LEFT); // Immediate reversal should be ignored
        snakeGame.move(); // Move in the current direction (RIGHT)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT into the food position
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Move snake to the edge of the grid
        for (int i = 0; i < 4; i++) {
            snakeGame.move(); // Move RIGHT 4 times to reach x=3
        }
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move RIGHT again to collide with the wall
        snakeGame.move();
        assertTrue(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
    }

    @Test
    public void testSelfCollision() {
        // Create a scenario where the snake collides with itself
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN to (2, 3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT to (1, 3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP to (1, 2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT to (2, 2) and collide with the body
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
    }
}