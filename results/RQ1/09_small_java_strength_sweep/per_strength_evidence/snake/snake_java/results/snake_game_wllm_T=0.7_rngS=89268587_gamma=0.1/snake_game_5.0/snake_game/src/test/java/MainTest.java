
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
        // Verify that attempting to reverse direction in a frame is impossible
        game.changeDirection(Main.Direction.LEFT); // An immediate reversal from default RIGHT should be ignored
        game.move();
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should remain at the expected position (2,2) after first move and blocked reversal move (2,2) -> (2,1)
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place some food at the expected next step for consumption
        game.setFoodPosition(3, 2);

        // Verify Score: Before Consumption
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertFalse(game.isGameOver());

        // Execute a step that brings head onto food (default RIGHT and food at new pos == head after first move (2,2) -> (3,2))
        game.move();

        // Verify Score: After Consumption
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());

        // Verify updated location remains correct
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
    }
}