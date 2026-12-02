
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main throws an exception: " + e.getMessage());
        }
        
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Verification is handled implicitly by the absence of an exception
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: 
        game.changeDirection(Main.Direction.LEFT);  // A07 = public void changeDirection(Direction direction) - ignored
        game.move();  // A08 = public void move()
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "A04 = public Point getHeadPosition()");  // Head should be at (3,2)
        assertEquals(0, game.getScore(), "A05 = public int getScore()");  // Score should be unchanged
        assertFalse(game.isGameOver(), "A06 = public boolean isGameOver()");  // Game should continue
        assertEquals(2, game.getSnakeLength(), "A14 = public int getSnakeLength()");  // Length should be unchanged
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: 
        game.setFoodPosition(3, 2);  // A09 = public void setFoodPosition(int x, int y) - food is set at (3,2)
        game.move();  // A08 = public void move()
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "A04 = public Point getHeadPosition()");  // Head should be at (3,2)
        assertEquals(1, game.getScore(), "A05 = public int getScore()");  // Score should be incremented to 1
        assertEquals(3, game.getSnakeLength(), "A14 = public int getSnakeLength()");  // Length should grow to 3
        assertFalse(game.isGameOver(), "A06 = public boolean isGameOver()");  // Game should continue
    }
}