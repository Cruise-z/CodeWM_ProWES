import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Execute Main.main with empty arguments
        Main.main(new String[]{});
        // Expectation: main() should return normally without throwing, doing no external IO, and leaving no persistent global state
        // This is implicit in not throwing and the absence of side-effect assertions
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
        // Calls: changeDirection(Main.Direction.LEFT); move(); then getHeadPosition(); getScore(); isGameOver(); getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as immediate opposite
        game.move(); // Head should move RIGHT from (2,2) to (3,2)
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(0, score, "Score should be 0");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length should be 2");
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
        // Calls: setFoodPosition(3, 2); move(); then getHeadPosition(); getScore(); getSnakeLength(); isGameOver()
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Head should move RIGHT from (2,2) to (3,2) and eat food, increasing score and length
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        int snakeLength = game.getSnakeLength();
        boolean gameOver = game.isGameOver();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(1, score, "Score should be 1");
        assertEquals(3, snakeLength, "Snake length should be 3");
        assertFalse(gameOver, "Game should not be over");
    }

    @Test
    public void testWallCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Calls: changeDirection(Main.Direction.DOWN); move(); changeDirection(Main.Direction.DOWN); move(); changeDirection(Main.Direction.DOWN); move(); changeDirection(Main.Direction.DOWN); move()
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Move to (2,3)
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Move to (2,4)
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Move to (2,5) which should be out of bound, causing game over
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // No effect as game is already over

        // Expected: isGameOver() should return true
        assertTrue(game.isGameOver(), "Game should be over");
    }

    @Test
    public void testSelfCollisionGameOver() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A06 = public boolean isGameOver()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Calls: changeDirection(Main.Direction.DOWN); move(); changeDirection(Main.Direction.LEFT); move(); changeDirection(Main.Direction.UP); move(); changeDirection(Main.Direction.LEFT); move()
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Move to (2,3)
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // Move to (1,3)
        game.changeDirection(Main.Direction.UP); // Change direction to UP
        game.move(); // Move to (1,2)
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // Move to (0,2) which should collide with tail, causing game over

        // Expected: isGameOver() should return true
        assertTrue(game.isGameOver(), "Game should be over");
    }

    @Test
    public void testResetFunctionality() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A03 = public void reset()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Calls: setFoodPosition(3, 2); move(); reset(); getHeadPosition(); getScore(); isGameOver(); getSnakeLength()
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Head should move RIGHT from (2,2) to (3,2) and eat food, increasing score and length
        game.reset(); // Reset game
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        int snakeLength = game.getSnakeLength();
        boolean gameOver = game.isGameOver();

        // Expected: getHeadPosition() returns new Main.Point(2, 2); getScore() returns 0; getSnakeLength() returns 2; isGameOver() returns false
        assertEquals(new Main.Point(2, 2), headPosition, "Head position should be (2,2)");
        assertEquals(0, score, "Score should be 0");
        assertEquals(2, snakeLength, "Snake length should be 2");
        assertFalse(gameOver, "Game should not be over");
    }
}