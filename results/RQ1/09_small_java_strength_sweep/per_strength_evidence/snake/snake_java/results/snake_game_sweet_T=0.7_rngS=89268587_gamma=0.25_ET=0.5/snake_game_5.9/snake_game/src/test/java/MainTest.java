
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
        
        // Action: Request reversing direction to LEFT
        game.changeDirection(Main.Direction.LEFT);
        
        // Check that the action is ignored, snake moves RIGHT and remains valid
        game.move();
        
        // Assertion: After attempting to turn left, head stays moving to right (ignores the immediate reversal request)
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT by default
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at a known safe spot (e.g., (3,2)), right in front of the initial starting direction
        game.setFoodPosition(3, 2);
        
        // Check that food is properly set at expected location
        assertNotNull(game.food);
        assertEquals(new Main.Point(3, 2), game.food);
        
        // Check that snake moves correctly towards and consumes the food at the expected head collision coordinates
        game.move();
        
        // Assertion: After 1 RIGHT move with food at expected head destination, snake's size grows, head occupies expected collision coordinates
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}