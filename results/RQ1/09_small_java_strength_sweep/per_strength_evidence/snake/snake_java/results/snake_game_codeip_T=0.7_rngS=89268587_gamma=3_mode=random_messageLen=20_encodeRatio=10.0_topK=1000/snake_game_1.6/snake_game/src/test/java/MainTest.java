import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test main entrypoint returns normally without side effects
    @Test
    public void testMainEntrypoint() {
        Main.main(new String[]{});
        // No assertion needed as long as main doesn't throw exceptions
    }

    // Test direction reversal is ignored and movement proceeds deterministically
    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction); // Initial direction

        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction should remain RIGHT

        game.move(); // Move in the current direction (RIGHT)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition); // Head should move to (3, 2)

        assertEquals(0, game.getScore()); // Score should remain 0
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(2, game.getSnakeLength()); // Snake length should remain 2
    }

    // Test food consumption increases score and length, head lands on food
    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3, 2)

        assertEquals(new Main.Point(2, 2), game.getHeadPosition()); // Initial head position

        game.move(); // Move RIGHT to (3, 2) where food is located
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition); // Head should now be at (3, 2)

        assertEquals(1, game.getScore()); // Score should increase to 1
        assertEquals(3, game.getSnakeLength()); // Snake length should increase to 3
        assertFalse(game.isGameOver()); // Game should not be over
    }
}