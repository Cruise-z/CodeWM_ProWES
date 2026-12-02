import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute the main method
        Main.main(new String[]{});
        // No assertions needed as main does not leave persistent global state and returns normally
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

        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Calls
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as it is the reverse of the current direction (RIGHT)
        game.move(); // This should move the snake to (3,2)
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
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

        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(4, 2); // Place food at (4,2)
        
        // Calls
        game.move(); // This should move the snake to (3,2) and eat food, growing the snake to length 3
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected
        assertEquals(new Main.Point(4, 2), headPosition);
        assertEquals(1, score);
        assertFalse(gameOver);
        assertEquals(3, snakeLength);
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.UP); // Change direction to UP
        game.move(); // This should move the snake to (2,1)
        game.move(); // This should move the snake to (2,0)
        game.changeDirection(Main.Direction.UP); // Change direction to UP again
        game.move(); // This should move the snake to (2,-1) and cause a wall collision

        // Calls
        game.move(); // Attempt to move again, which should do nothing as game is over
        boolean gameOver = game.isGameOver();

        // Expected
        assertTrue(gameOver);
    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // This should move the snake to (2,3)
        game.changeDirection(Main.Direction.RIGHT); // Change direction to RIGHT
        game.move(); // This should move the snake to (3,3)
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // This should move the snake to (3,4)

        // Calls
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // This should move the snake to (2,4) and cause a self collision with the original head at (2,2)
        boolean gameOver = game.isGameOver();

        // Expected
        assertTrue(gameOver);
    }
}