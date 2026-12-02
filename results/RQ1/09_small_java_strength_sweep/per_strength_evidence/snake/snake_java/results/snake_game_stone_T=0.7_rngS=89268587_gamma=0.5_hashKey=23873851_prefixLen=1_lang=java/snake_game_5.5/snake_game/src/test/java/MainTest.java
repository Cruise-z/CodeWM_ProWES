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
        // Try to reverse the direction immediately, should be ignored
        game.changeDirection(Main.Direction.LEFT);
        // Perform a move
        game.move();  // Head will move to (2, 2)

        // Assertions
        Main.Point head = new Main.Point(2, 2);  // Head moved to (1, 2) then (2, 2)
        assertEquals(head, game.getHeadPosition());  // Head position is correct
        assertEquals(0, game.getScore());  // Score did not increase
        assertFalse(game.isGameOver());  // Game is not over
        assertEquals(2, game.getSnakeLength());  // Snake length remains 2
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
        // Initial direction is RIGHT, place food, then move
        game.setFoodPosition(2, 2);  // Place food on (2, 2)
        game.changeDirection(Main.Direction.DOWN);  // Change to move down
        game.move();  // Head will move to (1, 3)
        game.changeDirection(Main.Direction.RIGHT);  // Change to move right
        game.move();  // Head will move to (2, 3)
        game.changeDirection(Main.Direction.UP);  // Change to move up
        game.move();  // Head will move to (2, 2) and eat food, grow to length 3

        // Assertions
        Main.Point head = new Main.Point(2, 2);  // Head moved to (1, 2) then (1, 3) then (2, 3) then (2, 2)
        assertEquals(head, game.getHeadPosition());  // Head positioned on (2, 2)
        assertEquals(1, game.getScore());  // Score incremented by 1
       assertFalse(game.isGameOver());  // Game is not over
        assertEquals(3, game.getSnakeLength());  // Snake length increased to 3
    }
}