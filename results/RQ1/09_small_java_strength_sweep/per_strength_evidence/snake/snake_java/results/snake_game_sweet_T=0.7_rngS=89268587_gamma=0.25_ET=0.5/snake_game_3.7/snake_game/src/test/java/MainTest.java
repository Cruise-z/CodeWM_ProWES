
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Call the main method without any arguments
        Main.main(new String[]{});
        // No assertions needed as the main method should run without side effects and return normally
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Create a new SnakeGame instance on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Change direction to LEFT, which should be ignored since default direction is RIGHT
        game.changeDirection(Main.Direction.LEFT);
        // Move the snake
        game.move();
        // Verify head position, score, game over state, and snake length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()

        // Create a new SnakeGame instance on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Set food position at (3,2)
        game.setFoodPosition(3, 2);
        // Move the snake to eat the food
        game.move();
        // Verify head position, score, game over state, and snake length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}