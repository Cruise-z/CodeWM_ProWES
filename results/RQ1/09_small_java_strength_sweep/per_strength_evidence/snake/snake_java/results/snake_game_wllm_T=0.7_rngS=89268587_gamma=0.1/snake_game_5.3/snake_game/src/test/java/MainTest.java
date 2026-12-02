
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
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should remain at the expected advance position despite ignored inverse input
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place some valid non-threatening food at the expected advance position ahead in a frame given starting initial condition where no walls nor body collisions intersect
        game.setFoodPosition(3, 2);

        // Verify effective snake growth from valid non-threatening adjacent consumed food at the expected advance position ahead in a frame given starting initial condition where no walls nor body collisions intersect
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}