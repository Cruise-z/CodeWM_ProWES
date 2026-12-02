
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects.
        // No assertions needed as the main method has no visible effect and does not return anything.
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

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.changeDirection(Main.Direction.LEFT); // This should be ignored as the current direction is RIGHT
        snakeGame.move(); // Move the snake to the right
        Main.Point headPosition = snakeGame.getHeadPosition();

        assertEquals(3, headPosition.x, "Head should be at x=3");
        assertEquals(2, headPosition.y, "Head should remain at y=2");
        assertEquals(0, snakeGame.getScore(), "Score should remain 0");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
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

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Move the snake to the right into the food
        Main.Point headPosition = snakeGame.getHeadPosition();

        assertEquals(3, headPosition.x, "Head should be at x=3");
        assertEquals(2, headPosition.y, "Head should remain at y=2");
        assertEquals(1, snakeGame.getScore(), "Score should be 1 after eating food");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should grow to 3");
    }
}