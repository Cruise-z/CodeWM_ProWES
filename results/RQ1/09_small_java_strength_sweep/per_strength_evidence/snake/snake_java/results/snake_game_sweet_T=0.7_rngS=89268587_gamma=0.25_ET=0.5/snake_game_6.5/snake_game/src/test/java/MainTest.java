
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT by default
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Verify initial state before any moves
        assertEquals(new Main.Point(2, 2), game.getHeadPosition()); // Middle of grid at creation
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Ignore immediate reversal request (FROM RIGHT) by calling LEFT
        game.changeDirection(Main.Direction.LEFT);
        // No effect on direction
        // A02 states initial right orientation
        // A07 states immediate reversals rejected
        
        // Make first legitimate move (still heading RIGHT by rule above)
        game.move();
        
        // Verify updated state (one valid RIGHT step was taken by rule above)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Advance head from initial to right (x++)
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT by default
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Verify initial state before any moves (default values)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition()); // Middle of grid at creation
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        
        // Place food at a known safe coordinate (avoiding collisions or snake positions)
        // Food at x=4 and y=2
        game.setFoodPosition(4, 2);

        // Make first legitimate move (heading RIGHT by default construction rule above)
        game.move();
        
        // Verify updated state (one valid RIGHT step was taken by rule above)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Advance head from initial to right (x++)
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        
        // Make head collide with new food placement (still heading RIGHT by rule above)
        game.move();
        
        // Verify updated state (consuming food at new head==food point)
        assertEquals(new Main.Point(4, 2), game.getHeadPosition()); // Advance head from prev location
        assertEquals(1, game.getScore());                         // Food consumed -> Increment +1 
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());                    // Growth +1 after consumption -> len = initial+1 
    }
}