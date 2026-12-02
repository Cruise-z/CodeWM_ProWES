import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()
        
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Ignored because current direction is RIGHT
        game.move();
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Expected head position after moving RIGHT
        assertEquals(0, game.getScore()); // Score unchanged
        assertFalse(game.isGameOver()); // Game not over
        assertEquals(2, game.getSnakeLength()); // Snake length unchanged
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
        game.setFoodPosition(3, 2);
        game.move();
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head lands on food
        assertEquals(1, game.getScore()); // Score incremented
        assertEquals(3, game.getSnakeLength()); // Snake length increased
        assertFalse(game.isGameOver()); // Game not over
    }
}