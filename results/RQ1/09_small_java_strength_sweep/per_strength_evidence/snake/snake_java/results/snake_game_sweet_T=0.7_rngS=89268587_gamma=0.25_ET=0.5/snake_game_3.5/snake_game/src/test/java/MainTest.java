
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

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move(); // Move right (default direction)

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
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

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        game.setFoodPosition(3, 2); // Set food at (3,2)
        game.move(); // Move right (default direction to food at (3,2))

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}