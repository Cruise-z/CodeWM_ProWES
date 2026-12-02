import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute the main method
        Main.main(new String[]{});
        // No assertions needed as main does not leave persistent global state
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A07 = public void changeDirection(Main.Direction direction)
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();

        // Verify the results
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(0, score, "Score should be 0");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        game.setFoodPosition(4, 2); // Place food at (4,2)
        // A08 = public void move()
        game.move(); // Move snake to (4,2) and eat food, grow snake to length 3
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();

        // Verify the results
        assertEquals(new Main.Point(4, 2), headPosition, "Head position should be (4,2)");
        assertEquals(1, score, "Score should be 1");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(3, snakeLength, "Snake length should be 3");
    }

    @Test
    public void testWallCollision() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Change direction to LEFT to move towards the wall
        game.changeDirection(Main.Direction.LEFT);
        game.changeDirection(Main.Direction.UP);
        game.changeDirection(Main.Direction.UP);
        game.changeDirection(Main.Direction.UP);
        game.changeDirection(Main.Direction.UP);
        game.changeDirection(Main.Direction.UP);
        // A08 = public void move()
        game.move(); // This should cause a wall collision
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // Verify the results
        assertTrue(gameOver, "Game should be over due to wall collision");
    }

    @Test
    public void testSelfCollision() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Change direction and make the snake bite itself
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // (4,2)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // (4,3)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // (4,4)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // (3,4)
        game.changeDirection(Main.Direction.UP);
        game.move(); // (3,3)
        game.changeDirection(Main.Direction.UP);
        game.move(); // (3,2) - should collide with the body at (3,2)
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();

        // Verify the results
        assertTrue(gameOver, "Game should be over due to self collision");
    }

    @Test
    public void testResetFunctionality() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Perform some actions
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // (3,2)
        game.setFoodPosition(4, 2); // Place food at (4,2)
        game.move(); // (4,2) and eat food, grow snake to length 3

        // A03 = public void reset()
        game.reset();

        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore()
        int score = game.getScore();
        // A06 = public boolean isGameOver()
        boolean gameOver = game.isGameOver();
        // A14 = public int getSnakeLength()
        int snakeLength = game.getSnakeLength();

        // Verify the results
        assertEquals(new Main.Point(2, 2), headPosition, "Head position should be (2,2) after reset");
        assertEquals(0, score, "Score should be 0 after reset");
        assertFalse(gameOver, "Game should not be over after reset");
        assertEquals(2, snakeLength, "Snake length should be 2 after reset");
    }
}