import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments, ensure no exceptions are thrown
        String[] args = {};
        Main.main(args);

        // No assertions needed as main() is expected to run normally without IO or side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Change direction to LEFT (immediate reversal), no-op
        game.changeDirection(Main.Direction.LEFT);
        
        // Make move, snake head should move RIGHT from default (2,2) to (3,2)
        game.move();

        // Check results
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        Main.Point actualHeadPosition = game.getHeadPosition();

        assertEquals(expectedHeadPosition.x, actualHeadPosition.x);
        assertEquals(expectedHeadPosition.y, actualHeadPosition.y);

        // Additional checks
        assertEquals(2, game.getScore());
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
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game on a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at coordinate (3,2)
        game.setFoodPosition(3, 2);
        
        // Make move, snake head should move RIGHT from default (2,2) to (3,2), where food is located
        game.move();

        // Check results
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        Main.Point actualHeadPosition = game.getHeadPosition();

        assertEquals(expectedHeadPosition.x, actualHeadPosition.x);
        assertEquals(expectedHeadPosition.y, actualHeadPosition.y);

        // Additional checks
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Initialize snake game on a 3x3 grid
        Main.SnakeGame game = new Main.SnakeGame(3, 3);

        // Change direction to LEFT (immediate reversal), no-op
        game.changeDirection(Main.Direction.LEFT);
    
        // Make move, snake head should move RIGHT from default (1,1) to (2,1)
        game.move();

        // Change direction to LEFT again
        game.changeDirection(Main.Direction.LEFT);
    
        // Make move, snake head should move LEFT from (2,1) to (1,1)
        game.move();

        // Make move, snake head should move LEFT again (1,1) to (0,1), hit the wall, game over
        game.move();

        // Check game state
        assertTrue(game.isGameOver());

    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Initialize snake game on a 3x3 grid
        Main.SnakeGame game = new Main.SnakeGame(3, 3);

        // Change direction to LEFT (immediate reversal), no-op
        game.changeDirection(Main.Direction.DOWN);

        // Make move, snake head should move RIGHT from default (1,1) to (1,2)
        game.move();

        // Change direction to LEFT again
        game.changeDirection(Main.Direction.DOWN);

        // Make move, snake head should move RIGHT from (1,2) to (1,3)
        game.move();

        // Change direction to LEFT again
        game.changeDirection(Main.Direction.DOWN);

        // Make move, snake head should move RIGHT from (1,3) to (1,4), hit the wall, game over
        game.move();

        // Check game state
        assertTrue(game.isGameOver());

    }

}