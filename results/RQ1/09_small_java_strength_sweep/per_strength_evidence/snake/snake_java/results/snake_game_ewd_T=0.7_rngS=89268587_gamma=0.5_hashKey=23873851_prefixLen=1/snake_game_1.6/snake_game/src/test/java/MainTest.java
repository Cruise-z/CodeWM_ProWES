import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Expected: Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        // No assertions needed as main() should return normally without any exceptions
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

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as it is the opposite direction
        game.move(); // Move the snake to the right
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition, "Head position is incorrect");
        assertEquals(0, score, "Score is incorrect");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length is incorrect");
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

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        game.setFoodPosition(3, 2); // Place food at (3, 2)
        game.move(); // Move the snake to (3, 2), which is the food position
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        int snakeLength = game.getSnakeLength();
        boolean gameOver = game.isGameOver();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), headPosition, "Head position is incorrect");
        assertEquals(1, score, "Score is incorrect");
        assertEquals(3, snakeLength, "Snake length is incorrect");
        assertFalse(gameOver, "Game should not be over");
    }

    @Test
    public void testWallCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A07 changeDirection(Main.Direction.RIGHT); A08 move(); A08 move(); A08 move(); A08 move(); A08 move(); then A06 isGameOver()
        game.changeDirection(Main.Direction.RIGHT); // Change direction to RIGHT
        game.move(); // Move to (3, 2)
        game.move(); // Move to (4, 2)
        game.move(); // Move to (5, 2) - This should cause a wall collision
        boolean gameOver = game.isGameOver();

        // Expected: isGameOver() returns true
        assertTrue(gameOver, "Game should be over due to wall collision");
    }

    @Test
    public void testSelfCollision() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A07 changeDirection(Main.Direction.DOWN); A08 move(); A07 changeDirection(Main.Direction.RIGHT); A08 move(); A07 changeDirection(Main.Direction.UP); A08 move(); A08 move(); then A06 isGameOver()
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Move to (2, 3)
        game.changeDirection(Main.Direction.RIGHT); // Change direction to RIGHT
        game.move(); // Move to (3, 3)
        game.changeDirection(Main.Direction.UP); // Change direction to UP
        game.move(); // Move to (3, 2)
        game.move(); // Move to (3, 1) - This should cause a self collision
        boolean gameOver = game.isGameOver();

        // Expected: isGameOver() returns true
        assertTrue(gameOver, "Game should be over due to self collision");
    }
}