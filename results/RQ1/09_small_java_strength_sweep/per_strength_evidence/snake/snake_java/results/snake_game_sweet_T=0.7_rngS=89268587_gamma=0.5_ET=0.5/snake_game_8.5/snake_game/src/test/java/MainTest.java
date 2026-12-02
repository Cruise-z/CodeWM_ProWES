import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A07 = public void changeDirection(Main.Direction direction)
        game.changeDirection(Main.Direction.LEFT);
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(headPosition.x, 3);
        assertEquals(headPosition.y, 2);
        // A05 = public int getScore()
        assertEquals(game.getScore(), 0);
        // A06 = public boolean isGameOver()
        assertFalse(game.isGameOver());
        // A14 = public int getSnakeLength()
        assertEquals(game.getSnakeLength(), 2);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        game.setFoodPosition(3, 2);
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(headPosition.x, 3);
        assertEquals(headPosition.y, 2);
        // A05 = public int getScore()
        assertEquals(game.getScore(), 1);
        // A14 = public int getSnakeLength()
        assertEquals(game.getSnakeLength(), 3);
        // A06 = public boolean isGameOver()
        assertFalse(game.isGameOver());
    }
}