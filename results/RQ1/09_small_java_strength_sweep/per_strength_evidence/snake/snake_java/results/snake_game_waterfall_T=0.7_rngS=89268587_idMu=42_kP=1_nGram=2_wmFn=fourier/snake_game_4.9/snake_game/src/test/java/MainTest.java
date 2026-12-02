import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main() runs without throwing exceptions and leaves no side effects
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: changeDirection(Main.Direction.LEFT); move(); then getHeadPosition(); getScore(); isGameOver(); getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // This should be ignored since current direction is RIGHT
        game.move(); // Move RIGHT from (2,2) to (3,2)
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: setFoodPosition(3, 2); move(); then getHeadPosition(); getScore(); getSnakeLength(); isGameOver()
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move RIGHT from (2,2) to (3,2), consume food
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertFalse(gameOver);
        assertEquals(3, snakeLength);
    }
}