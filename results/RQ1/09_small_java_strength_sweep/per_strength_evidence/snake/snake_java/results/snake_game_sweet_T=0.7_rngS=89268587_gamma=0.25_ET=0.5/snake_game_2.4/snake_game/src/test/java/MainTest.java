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
        // Current direction is RIGHT by default
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move(); // Move right from initial position

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "Head should be at x=3");
        assertEquals(2, headPosition.y, "Head should be at y=2");
        assertEquals(0, game.getScore(), "Score should remain 0");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2");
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
        game.move(); // Move right from initial position, onto food

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "Head should be at x=3");
        assertEquals(2, headPosition.y, "Head should be at y=2");
        assertEquals(1, game.getScore(), "Score should be incremented to 1");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should grow to 3");
    }
}