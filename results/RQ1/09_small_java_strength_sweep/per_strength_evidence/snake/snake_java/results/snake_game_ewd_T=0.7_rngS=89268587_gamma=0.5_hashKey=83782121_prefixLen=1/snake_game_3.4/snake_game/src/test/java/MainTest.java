import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM
        String[] args = {};
        
        // Calls: Main.main with empty args {}
        Main.main(args);

        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        // Calls: changeDirection(Main.Direction.LEFT); move(); then getHeadPosition(); getScore(); isGameOver(); getSnakeLength()
        snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        boolean gameOver = snakeGame.isGameOver();
        int snakeLength = snakeGame.getSnakeLength();

        // Expected: headPosition is new Main.Point(3, 2); score is 0; gameOver is false; snakeLength is 2
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
        
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        // Calls: setFoodPosition(3, 2); move(); then getHeadPosition(); getScore(); getSnakeLength(); isGameOver()
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        int snakeLength = snakeGame.getSnakeLength();
        boolean gameOver = snakeGame.isGameOver();
        
        // Expected: headPosition is new Main.Point(3, 2); score is 1; snakeLength is 3; gameOver is false
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertEquals(3, snakeLength);
        assertFalse(gameOver);
        
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
    }
}