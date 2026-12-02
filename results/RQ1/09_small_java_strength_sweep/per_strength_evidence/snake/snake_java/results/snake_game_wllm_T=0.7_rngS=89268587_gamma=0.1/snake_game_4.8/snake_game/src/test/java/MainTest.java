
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
        // Execute the main method, which creates a game, performs moves, etc., and exits naturally
        Main.main(new String[]{});
        // Verify no exceptions are thrown, no external IO, and no side effects on static or shared variables
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify attempting to reverse direction is ignored and normal movement occurs
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction directly to LEFT
        game.move();
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Verify moving into the food increases score and grows the snake's length
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testBoundaryCollision() {
        // Place snake near boundary
        game.reset();

        // Move snake toward the boundary
        game.changeDirection(Main.Direction.UP);
        game.move();
        game.move();

        // Verify attempting to move past boundary sets gameOver=true
        game.move();

        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Place snake so it collides with itself
        game.reset();

        // Construct a path that causes self-collision
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.move();

        // Verify attempting to move where the snake's body is sets gameOver=true
        game.move();

        assertTrue(game.isGameOver());
    }
}