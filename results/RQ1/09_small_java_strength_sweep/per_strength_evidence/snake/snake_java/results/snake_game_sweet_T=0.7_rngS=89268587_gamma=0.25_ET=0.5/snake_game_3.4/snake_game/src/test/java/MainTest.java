
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Call the main method without any arguments
        Main.main(new String[]{});
        // No assertions needed as the main method should return normally without side effects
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Current head is at (2,2) facing RIGHT by default
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move(); // Move RIGHT to (3,2)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition);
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Current head is at (2,2) facing RIGHT by default
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move RIGHT to (3,2) and eat food
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}