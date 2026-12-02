
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test the main entrypoint behavior
    @Test
    public void testMainEntrypoint() {
        // Call Main.main with empty args
        Main.main(new String[]{});
        // Since the main method is deterministic and does not have any side effects, we only assert that no exceptions are thrown.
        // This test ensures that the main method runs to completion without crashing.
    }

    // Test that direction reversal is ignored and movement proceeds deterministically
    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Attempt to change direction to the opposite direction
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move right from the initial position (2,2) to (3,2)
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to down and move to (3,3)
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        assertEquals(new Main.Point(3, 3), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to left and move to (2,3)
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        assertEquals(new Main.Point(2, 3), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to up and move to (2,2)
        game.changeDirection(Main.Direction.UP);
        game.move();
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // Test that food consumption increases score and snake length, head lands on food
    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Initial head position should be (2,2)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());

        // Move right from the initial position (2,2) to (3,2), consume food
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(3, game.getSnakeLength());

        // Place more food at (4,2)
        game.setFoodPosition(4, 2);

        // Move right from the new head position (3,2) to (4,2), consume food
        game.move();
        assertEquals(new Main.Point(4, 2), game.getHeadPosition());
        assertEquals(2, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(4, game.getSnakeLength());

        // Check the game has the correct state after consuming two pieces of food
        assertEquals(new Main.Point(4, 2), game.getHeadPosition());
        assertEquals(2, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(4, game.getSnakeLength());
    }
}