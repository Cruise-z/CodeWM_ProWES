
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class MainTest {
    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        // Initialize a new SnakeGame instance before each test
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main method runs without exceptions or side effects
        Main.main(new String[]{});
        // No assertions needed as the method should simply execute without errors
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Setup: Initial direction is RIGHT by default
        // Actions:
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move(); // Move in the current direction (RIGHT)
        // Expected:
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(0, game.getScore()); // Score should remain 0
        assertFalse(game.isGameOver()); // Game should continue
        assertEquals(2, game.getSnakeLength()); // Length should remain 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Setup: Place food at (3, 2)
        game.setFoodPosition(3, 2);
        // Actions:
        game.move(); // Move RIGHT onto the food at (3, 2)
        // Expected:
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(1, game.getScore()); // Score should increase to 1
        assertEquals(3, game.getSnakeLength()); // Length should increase to 3
        assertFalse(game.isGameOver()); // Game should continue
    }
}