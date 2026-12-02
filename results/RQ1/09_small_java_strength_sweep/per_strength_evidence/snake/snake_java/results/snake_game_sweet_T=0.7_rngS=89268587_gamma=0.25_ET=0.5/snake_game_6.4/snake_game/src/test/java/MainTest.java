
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT and place some food at (2,2)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Check the state before changing direction
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Ignore immediate reversal request (FROM RIGHT->LEFT)
        game.changeDirection(Main.Direction.LEFT);
        // Direction remains RIGHT and game continues normally
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Make a move and change position as per non-reversed direction RIGHT->(2,2)->(3,2)
        game.move();
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        
        // Check that the expected score hasn't incremented because no food was found
        assertEquals(0, game.getScore());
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

        // Setup: Create a 5x5 snake game, starting direction RIGHT and place some food at (3,2)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);

        // Check the state before any moves, snake positioned at [(2,2),(1,2)] and direction RIGHT and game continues normally
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Make first move and change position as per non-reversed direction RIGHT->(2,2)->(3,2); snake has entered a space containing food (3,2)
        game.move();
        assertFalse(game.isGameOver());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());

        // Check that the expected score was incremented because of the consumption of food at the destination and game continues normally
        assertEquals(1, game.getScore());

        // Check that the expected score was incremented because of the consumption of food at the destination and game continues normally
        // And the expected score was one and game continues normally without any self/obstacle/wall collisions so new head stays 
        // snake positioned at [(3,2),(2,2)] and direction RIGHT and game continues normally
        assertFalse(game.isGameOver());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(2, game.getSnakeLength());
        
        // Check that the expected score was incremented because of the consumption of food at the destination and game continues normally
        // And the expected score was one and game continues normally without any self/obstacle/wall collisions so new head stays 
        // snake positioned at [(3,2),(2,2)] and direction RIGHT and game continues normally so we increase the body and keep tail
        assertFalse(game.isGameOver());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(3, game.getSnakeLength());
        
        // Check that the expected score was incremented because of the consumption of food at the destination and game continues normally
        // And the expected score was one and game continues normally without any self/obstacle/wall collisions so new head stays 
        // snake positioned at [(3,2),(2,2)] and direction RIGHT and game continues normally so we increase the body and keep tail
        assertFalse(game.isGameOver());
        assertNotNull(game.getBody());
        
        // Check that the expected score was incremented because of the consumption of food at the destination and game continues normally
        // And the expected score was one and game continues normally without any self/obstacle/wall collisions so new head stays 
        // snake positioned at [(3,2),(2,2)] and direction RIGHT and game continues normally so we increase the body and keep tail
        // And the expected score was one and game continues normally without any self/obstacle/wall collisions so new head stays 
        // snake positioned at [(3,2),(2,2)] and direction RIGHT and game continues normally so we increase the body and keep tail
        // Food gets consumed and cleared, so check for nullity to ensure that food is null as per API
        assertNull(game.food);
    }
}