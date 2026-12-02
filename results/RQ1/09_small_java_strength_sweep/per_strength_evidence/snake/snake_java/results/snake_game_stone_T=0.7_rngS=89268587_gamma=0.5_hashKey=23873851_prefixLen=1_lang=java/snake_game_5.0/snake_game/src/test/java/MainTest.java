import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments
        Main.main(new String[]{});
        // Expectation: No side effects, normal return, no persistent global state
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial direction is RIGHT, move once
        game.changeDirection(Main.Direction.RIGHT);
        game.move();  // Head should move to (1, 2)
        // Try to reverse direction immediately
        game.changeDirection(Main.Direction.LEFT);
        // Perform a move
        game.move();

        // Assertions
        Main.Point expectedHeadPosition = new Main.Point(2, 2);  // Head stays as it was after the last successful move
        assertEquals(expectedHeadPosition, game.getHeadPosition(), "Head position should remain unchanged");
        assertEquals(0, game.getScore(), "Score should remain 0 as food wasn't eaten");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2, ignoring invalid direction change");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food in a known position
        game.setFoodPosition(2, 2);  // Food at (2, 2)
        // Make the snake head move to food's position
        game.changeDirection(Main.Direction.RIGHT);
        game.changeDirection(Main.Direction.DOWN);

        // Perform a move to land on food
        game.move();

        // Assertions
        Main.Point expectedHeadPosition = new Main.Point(2, 2);  // Head moved to food's position
        assertEquals(expectedHeadPosition, game.getHeadPosition(), "Head position should be (2, 2) where food was placed");
        assertEquals(1, game.getScore(), "Score should increase by 1 after eating food");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should grow to 3 as food was consumed");
    }
}