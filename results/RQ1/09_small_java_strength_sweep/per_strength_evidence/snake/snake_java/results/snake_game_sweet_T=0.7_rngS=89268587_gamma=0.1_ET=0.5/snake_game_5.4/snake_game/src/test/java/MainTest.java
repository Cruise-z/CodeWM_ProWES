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
        game.move(); // Move one step in the current direction (RIGHT)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition); // Head should move to (3,2)
        assertEquals(0, game.getScore()); // Score should remain 0
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(2, game.getSnakeLength()); // Snake length should remain 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2) on a 5x5 grid
        game.setFoodPosition(3, 2);
        game.move(); // Move one step in the current direction (RIGHT)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition); // Head should move to (3,2)
        assertEquals(1, game.getScore()); // Score should increase to 1
        assertEquals(3, game.getSnakeLength()); // Snake length should increase to 3
        assertFalse(game.isGameOver()); // Game should not be over
    }
}