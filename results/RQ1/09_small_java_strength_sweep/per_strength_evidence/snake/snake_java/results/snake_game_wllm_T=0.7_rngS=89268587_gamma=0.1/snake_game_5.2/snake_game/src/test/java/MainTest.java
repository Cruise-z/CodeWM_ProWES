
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
        // Verify that attempting to reverse direction is ignored
        game.changeDirection(Main.Direction.LEFT); // Attempt opposite direction of initial RIGHT
        game.move(); // Execute a move with current direction (ignoring the attempted reverse LEFT)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Verify head moved to the right (default direction)
        assertEquals(0, game.getScore()); // Verify score remained unchanged
        assertFalse(game.isGameOver()); // Verify game has not ended
        assertEquals(2, game.getSnakeLength()); // Verify snake length remains unchanged
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at the target position ahead in the snake's movement path (default: to the right)
        game.setFoodPosition(3, 2);

        // Verify initial state before move (default: at the point (2,2))
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertFalse(game.isGameOver());

        // Execute the move with current direction to eat food (default: to the right)
        game.move();

        // Verify updated state (default: at the point (3,2) after eating food at the target position)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore()); // Verify score increased
        assertEquals(3, game.getSnakeLength()); // Verify snake length increased
        assertFalse(game.isGameOver()); // Verify game has not ended
    }
}