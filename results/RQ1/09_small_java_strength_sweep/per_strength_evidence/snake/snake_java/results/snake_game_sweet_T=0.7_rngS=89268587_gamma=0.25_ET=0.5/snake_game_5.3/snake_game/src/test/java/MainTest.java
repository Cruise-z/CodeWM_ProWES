
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Call the main method without any arguments
        Main.main(new String[]{});
        // No assertions needed to check for normal return or side effects, per API contract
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

        // Actions:
        // A07 changeDirection(Main.Direction.LEFT)
        game.changeDirection(Main.Direction.LEFT);
        // A08 move()
        game.move();

        // Assertions:
        // A04 getHeadPosition() returns new Main.Point(3, 2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // A05 getScore() returns 0
        assertEquals(0, game.getScore());
        // A06 isGameOver() returns false
        assertFalse(game.isGameOver());
        // A14 getSnakeLength() returns 2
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

        // Actions:
        // A09 setFoodPosition(3, 2)
        game.setFoodPosition(3, 2);
        // A08 move()
        game.move();

        // Assertions:
        // A04 getHeadPosition() returns new Main.Point(3, 2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // A05 getScore() returns 1
        assertEquals(1, game.getScore());
        // A14 getSnakeLength() returns 3
        assertEquals(3, game.getSnakeLength());
        // A06 isGameOver() returns false
        assertFalse(game.isGameOver());
    }
}