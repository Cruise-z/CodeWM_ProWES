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
        // Initial direction is RIGHT, changing to LEFT should be ignored
        game.changeDirection(Main.Direction.LEFT);
        // Move should go RIGHT, not LEFT
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Head should move to (3,2)
        assertEquals(2, headPosition.y);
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
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        // Move RIGHT towards food
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Head should land on food at (3,2)
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore()); // Score should increase by 1
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // Length should grow by 1
    }
}