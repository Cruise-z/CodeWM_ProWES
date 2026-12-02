import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments, ensure no exceptions are thrown
        String[] args = {};
        Main.main(args);
        // No assertions needed as long as main completes without throwing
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
        game.changeDirection(Main.Direction.LEFT); // Requesting opposite direction (ignored)
        game.move(); // Head should move to (1,2)
        Main.Point headPosition = game.getHeadPosition();

        // Expect head position at (1,2) on a 5x5 grid
        assertEquals(new Main.Point(1, 2), headPosition);
        // Expect no increase in score
        assertEquals(0, game.getScore());
        // Expect no game over
        assertFalse(game.isGameOver());
        // Expect snake length to remain 2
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(2, 2); // Place food at (2,2)
        game.changeDirection(Main.Direction.DOWN); // Change direction to move towards food
        game.move(); // Head should move to (1,2) then (1,3) then (1,4) and finally (2,2)
        Main.Point headPosition = game.getHeadPosition();

        // Expect head position at (2,2) on a 5x5 grid
        assertEquals(new Main.Point(2, 2), headPosition);
        // Expect increase in score by 1
        assertEquals(1, game.getScore());
        // Expect no game over
        assertFalse(game.isGameOver());
        // Expect snake length to grow to 3
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.UP); // Change direction to move into wall
        game.move(); // Head should move to (2,1) then go out of bounds (2,0)
        game.move(); // Expect game over

        // Expect head position at boundary (2,1)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(2, 0), headPosition);
        // Expect game over
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.DOWN); // Change direction to move
        game.move(); // Head should move to (1,2) then (1,3) then (1,4) then (1,5) which wraps around to (1,1)
        game.changeDirection(Main.Direction.RIGHT); // Change direction to move into self
        game.move(); // Head should move to (2,1) then collide with tail
        game.move(); // Expect game over

        // Expect head position at boundary (1,1)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(2, 2), headPosition);
        // Expect game over
        assertTrue(game.isGameOver());
    }

    @Test
    public void testReset() {
        // A02 = public SnakeGame(int width, int height)
        // A08 = public void move()
        // A09 = public void setFoodPosition(int x, int y)
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A03 = public void reset()
        // A14 = public int getSnakeLength()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.DOWN); // Change direction to move
        game.setFoodPosition(2, 2); // Place food at (2,2)
        game.move(); // Head should move to (1,2) then (1,3) then (1,4) then (1,5) which wraps around to (1,1)
        game.changeDirection(Main.Direction.RIGHT); // Change direction to move into self
        game.move(); // Head should move to (2,1) then collide with tail
        game.move(); // Expect game over

        // Reset game
        game.reset();

        // Expect head position at initial (1,2)
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(2, 2), headPosition);
        // Expect no game over
        assertFalse(game.isGameOver());
        // Expect no increase in score
        assertEquals(0, game.getScore());
        // Expect snake length to reset to 2
        assertEquals(2, game.getSnakeLength());
    }
}