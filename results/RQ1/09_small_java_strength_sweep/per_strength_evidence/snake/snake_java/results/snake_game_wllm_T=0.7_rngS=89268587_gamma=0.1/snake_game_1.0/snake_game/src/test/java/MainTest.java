import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // No exception should be thrown and no external IO should occur
        Main.main(new String[]{});
        // No assertions needed as the main method is expected to return normally without side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        game.setFoodPosition(3, 2);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Move the snake to the edge of the grid
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        game.move();
        game.move();
        game.move();
        game.move();

        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Create a scenario where the snake collides with itself
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.move();

        assertTrue(game.isGameOver());
    }
}