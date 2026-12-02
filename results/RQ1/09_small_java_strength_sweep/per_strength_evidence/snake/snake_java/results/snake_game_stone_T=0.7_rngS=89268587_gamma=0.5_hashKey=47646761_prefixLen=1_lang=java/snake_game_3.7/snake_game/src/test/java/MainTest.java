import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Calls: 
        // A07 changeDirection(Main.Direction.LEFT);
        snakeGame.changeDirection(Main.Direction.LEFT);
        // A08 move();
        snakeGame.move();
        // A04 getHeadPosition();
        Main.Point headPosition = snakeGame.getHeadPosition();
        // A05 getScore();
        int score = snakeGame.getScore();
        // A06 isGameOver();
        boolean gameOver = snakeGame.isGameOver();
        // A14 getSnakeLength();
        int snakeLength = snakeGame.getSnakeLength();
        // Expected: 
        // getHeadPosition() returns new Main.Point(3, 2);
        assertEquals(new Main.Point(3, 2), headPosition);
        // getScore() returns 0;
        assertEquals(0, score);
        // isGameOver() returns false;
        assertFalse(gameOver);
        // getSnakeLength() returns 2
        assertEquals(2, snakeLength);
        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT, length=2;
        // A07 ignores immediate reversal LEFT;
        // A08 moves RIGHT to (3,2); no food or collision;
        // score unchanged; length unchanged; game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Calls: 
        // A09 setFoodPosition(3, 2);
        snakeGame.setFoodPosition(3, 2);
        // A08 move();
        snakeGame.move();
        // A04 getHeadPosition();
        Main.Point headPosition = snakeGame.getHeadPosition();
        // A05 getScore();
        int score = snakeGame.getScore();
        // A14 getSnakeLength();
        int snakeLength = snakeGame.getSnakeLength();
        // A06 isGameOver();
        boolean gameOver = snakeGame.isGameOver();
        // Expected: 
        // getHeadPosition() returns new Main.Point(3, 2);
        assertEquals(new Main.Point(3, 2), headPosition);
        // getScore() returns 1;
        assertEquals(1, score);
        // getSnakeLength() returns 3;
        assertEquals(3, snakeLength);
        // isGameOver() returns false
        assertFalse(gameOver);
        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT;
        // setting food at (3,2) meets A09 preconditions;
        // A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food;
        // no collision so game continues
    }
}