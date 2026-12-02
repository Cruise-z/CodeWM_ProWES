import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call Main.main with empty arguments
        Main.main(new String[]{});

        // This test ensures that Main.main returns normally without throwing exceptions,
        // performing IO, or leaving persistent state. No further assertions needed as the method
        // is specified to return without external interactions.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: changeDirection(Main.Direction.LEFT); move(); then getHeadPosition(); getScore(); isGameOver(); getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move(); // Moves RIGHT from (2,2) to (3,2)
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
        game.move(); // Moves RIGHT from (2,2) to (3,2), consuming food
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