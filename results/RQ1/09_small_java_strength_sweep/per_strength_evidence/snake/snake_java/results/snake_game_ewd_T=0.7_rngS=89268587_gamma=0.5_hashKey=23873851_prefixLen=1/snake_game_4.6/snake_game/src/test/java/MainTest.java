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
        game.changeDirection(Main.Direction.LEFT); // Requesting LEFT when current direction is RIGHT is ignored

        game.move(); // Head should move RIGHT from (2,2) to (3,2)
        Main.Point headPosition = game.getHeadPosition();

        // Verify the correct state after moving once
        assertEquals(new Main.Point(3, 2), headPosition); // Head moved to (3,2)
        assertEquals(0, game.getScore()); // Score unchanged
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(2, game.getSnakeLength()); // Length unchanged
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

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3,2) which is within bounds and not on snake

        game.changeDirection(Main.Direction.RIGHT); // Change direction from default RIGHT

        game.move(); // Head will move RIGHT from (2,2) to (3,2) and eat food

        Main.Point headPosition = game.getHeadPosition();

        // Verify the correct state after moving and consuming food
        assertEquals(new Main.Point(3, 2), headPosition); // Head moved to (3,2)
        assertEquals(1, game.getScore()); // Score incremented by 1
        assertFalse(game.isGameOver()); // Game is not over
        assertEquals(3, game.getSnakeLength()); // Length incremented by 1 due to food consumption
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.UP); // Change direction from default RIGHT

        // Move the snake to a wall (top wall collision test)
        game.move(); game.move(); game.move(); game.move(); game.move();

        // Verify the correct state after moving and hitting the wall (top)
        assertTrue(game.isGameOver(), "Wall collision did not trigger gameOver");
    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.DOWN); // Change direction from default RIGHT

        // Make the snake longer to create a self-collision scenario
        game.setFoodPosition(2, 3); game.move();  // Snake now at [(2,3),(2,2)]
        game.setFoodPosition(2, 4); game.move();  // Snake now at [(2,4),(2,3),(2,2)]
        game.setFoodPosition(2, 5); game.move();  // Snake now at [(2,5),(2,4),(2,3),(2,2)]

        // Change direction back towards the body segment at (2,4) to create a self-collision
        game.changeDirection(Main.Direction.UP); game.move();

        // Verify the correct state after moving and hitting itself (self-collision)
        assertTrue(game.isGameOver(), "Self collision did not trigger gameOver");
    }

    @Test
    public void testResetFunctionality() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A03 = public void reset()
        // A014 = public int getSnakeLength()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(2, 3); game.changeDirection(Main.Direction.DOWN); game.move(); game.move(); game.setScore(5);
        game.setSnakeLength(4);
        game.setGameOver(true);

        // Verify state before reset
        Main.Point headBeforeReset = new Main.Point(2, 3); 
        Main.Point headActualBeforeReset = game.getHeadPosition();

        // Perform a move to advance state before reset
        game.changeDirection(Main.Direction.UP); game.move();

        // Reset game state
        game.reset();

        // Verify state after reset
        Main.Point headExpectedAfterReset = new Main.Point(2,2); 
        Main.Point headActualAfterReset = game.getHeadPosition();

        // Assertions
        // Before reset
        assertEquals(headBeforeReset.x , headActualBeforeReset.x , "Head X-coordinate mismatch before reset");
        assertEquals(headBeforeReset.y , headActualBeforeReset.y , "Head Y-coordinate mismatch before reset");
        
        // After reset
        assertEquals(2, game.getWidth() );
        assertEquals(5, game.getHeight());
        assertEquals(headExpectedAfterReset.x , headActualAfterReset.x , "Head X-coordinate mismatch after reset");
        assertEquals(headExpectedAfterReset.y , headActualAfterReset.y, "Head Y-coordinate mismatch after reset");
        assertEquals(2, game.getScore(), "Score not reset correctly after calling reset()");
        assertEquals(2, game.getSnakeLength(), "Length not reset correctly after calling reset()");
        assertFalse(game.isGameOver(), "GameOver not set to false correctly after calling reset()");
        assertNull(game.getFood(), "Food not set to null correctly after calling reset()");
        // No more checks on body since it should be [(2,2),(1,2)] after the default reset
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetInvalidFoodPosition_OutOfBounds() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(5, 2); // This should be considered invalid (x=5 is out-of-bounds for width 5 grid)

        // Expect IllegalArgumentException
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetInvalidFoodPosition_SnakeBodyPosition() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(2, 2); // This should be considered invalid (x=2, y=2) is on snake head initially
        
        // Expect IllegalArgumentException
    }

}