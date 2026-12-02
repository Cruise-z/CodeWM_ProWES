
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
        // Verify no exceptions are thrown, no static or instance modifications, etc., implicitly verified
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify attempting to reverse direction directly is ignored
        game.changeDirection(Main.Direction.LEFT); // opposite of initial RIGHT
        game.move(); // continues right (default, ignoring LEFT command)

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at the point in front of the snake's head after first move (default RIGHT)
        game.move(); // snakes head is now at (2,2)
        game.setFoodPosition(3, 2);

        // Verify moving forward lands on food (consuming the food)
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        // Place some obstacle to ensure self-collision, manually constructing sequence for assurance
        game.changeDirection(Main.Direction.DOWN);
        game.move();       // Down to (2,3), still (2,2), still (2,1)
        game.changeDirection(Main.Direction.LEFT);
        game.move();       // Left, head: (2,0), still (2,1)
        game.changeDirection(Main.Direction.DOWN);
        game.move();       // Down, head: (2,0), still (2,0), still (2,0)
        game.move();       // Down again triggers collision because new head: (2,0), already snake's point!

        assertTrue(game.isGameOver());
    }
}