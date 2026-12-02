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
        // Execute the main method, which creates a game, performs moves, and exits naturally
        Main.main(new String[]{});
        // Verify that no exceptions are thrown and no side effects occur by the main method
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head=(2,2)
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction to LEFT
        game.move(); // Move one step with current direction RIGHT
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should move to (3,2)
        assertEquals(0, game.getScore()); // Score should remain 0
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(2, game.getSnakeLength()); // Snake length should remain 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at position (3,2)
        game.setFoodPosition(3, 2);
        // Move one step with current direction RIGHT towards food
        game.move();
        // Verify head position moved to food (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // Verify score increased
        assertEquals(1, game.getScore());
        // Verify snake length increased
        assertEquals(3, game.getSnakeLength());
        // Verify game not over
        assertFalse(game.isGameOver());
    }
}