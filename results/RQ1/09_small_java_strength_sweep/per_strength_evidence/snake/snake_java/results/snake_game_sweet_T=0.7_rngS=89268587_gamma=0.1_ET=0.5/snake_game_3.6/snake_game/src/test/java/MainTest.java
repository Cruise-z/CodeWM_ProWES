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
        // Execute the main method, which creates a game, performs moves, and exits normally
        Main.main(new String[]{});
        // Verify that no exceptions are thrown and no side effects occur
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initially, the direction is RIGHT by default
        game.changeDirection(Main.Direction.LEFT); // Requesting LEFT should be ignored
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition); // Head should remain at (3, 2)
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);
        game.move(); // Move RIGHT into the food position
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition); // Head should be at (3, 2)
        assertEquals(1, game.getScore()); // Score should be incremented
        assertEquals(3, game.getSnakeLength()); // Snake length should increase by 1
        assertFalse(game.isGameOver());
    }
}