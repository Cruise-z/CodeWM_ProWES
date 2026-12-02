import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main without arguments, which should run normally without IO or side effects
        Main.main(new String[]{});
        // No assertions needed as long as main does not throw an exception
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

        // Initialize snake game with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Initial state: head = (2,2), direction = RIGHT, length = 2
        // Requesting opposite direction (LEFT) should be ignored
        game.changeDirection(Main.Direction.LEFT);
        // Perform a move
        game.move();
        // Head should be at (3,2) after moving RIGHT once
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        assertEquals(expectedHeadPosition, game.getHeadPosition(), "Head position should be (3,2) after moving RIGHT once");

        // Score, game state, and snake length should remain unchanged
        assertEquals(0, game.getScore(), "Score should remain 0 after ignoring reversal");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after ignoring reversal");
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

        // Initialize snake game with a 5x5 grid
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        // Perform a move
        game.move();
        // Head should be at food position (3,2) after moving RIGHT once
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        assertEquals(expectedHeadPosition, game.getHeadPosition(), "Head position should be (3,2) after moving RIGHT once");

        // Score should be increased to 1, snake length to 3, game should not be over
        assertEquals(1, game.getScore(), "Score should be 1 after eating food");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should be 3 after eating food");
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game with a 3x3 grid
        Main.SnakeGame game = new Main.SnakeGame(3, 3);

        // Change direction to LEFT and move to create a scenario for wall collision
        game.changeDirection(Main.Direction.LEFT);
        game.move();  // Head will move to (1,1)
        game.changeDirection(Main.Direction.UP);
        game.move();  // Head will move to (1,0)
        game.changeDirection(Main.Direction.UP);
        game.move();  // Head will move to (1,-1), which is out of bounds

        // Game should be over
        assertTrue(game.isGameOver(), "Game should be over due to wall collision");

        // Head, score, and snake length should remain unchanged from last valid move
        Main.Point expectedHeadPosition = new Main.Point(1, 0);
        assertEquals(expectedHeadPosition, game.getHeadPosition(), "Head position should remain at (1,0) after collision");

        // Score and snake length should remain unchanged
        assertEquals(0, game.getScore(), "Score should remain 0 after collision");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after collision");
    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Initialize snake game with a 3x3 grid
        Main.SnakeGame game = new Main.SnakeGame(3, 3);

        // Make the necessary moves to create a scenario for self collision
        game.changeDirection(Main.Direction.DOWN); // (1,1)->(1,2)
        game.move();
        game.changeDirection(Main.Direction.RIGHT); // (1,2)->(2,2)
        game.move();

        // Now snake is at [(2,2),(1,2),(1,1)]
        // Change direction and make a move that causes self collision
        game.changeDirection(Main.Direction.UP);     // (2,2)->(2,1)->self-collision (1,1)->gameover
        game.move();  // Head will move to (1,1), overlapping with tail
        game.move();  // Second move to trigger self collision check and set gameOver to true

        // Game should be over
        assertTrue(game.isGameOver(), "Game should be over due to self collision");

        // Head, score, and snake length should remain unchanged from last valid move
        Main.Point expectedHeadPosition = new Main.Point(2, 2); // Last valid move position was (1,2), not self-collision position (1,1)
        assertEquals(expectedHeadPosition, game.getHeadPosition(), "Head position should remain at (1,2) after collision");

        // Score and snake length should remain unchanged
        assertEquals(0, game.getScore(), "Score should remain 0 after collision");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after collision");
    }
}