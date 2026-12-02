import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        Exception exception = null;
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            exception = e;
        }

        // Calls: A01 = public static void main(String[] args) with args = new String[]{}

        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        assertNull(exception, "Main.main did throw an exception");

        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: 
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: 
        assertEquals(new Main.Point(3, 2), headPosition, "After move() from initial RIGHT direction, head position should be (3, 2) on a 5×5 grid");
        assertEquals(0, score, "Score should be 0 after move()");
        assertFalse(gameOver, "Game should continue, gameOver should be false after move()");
        assertEquals(2, snakeLength, "Snake length should be 2 after move() without eating food");

        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);  // Setting food position to (3, 2)

        // Calls: 
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        int snakeLength = game.getSnakeLength();
        boolean gameOver = game.isGameOver();

        // Expected: 
        assertEquals(new Main.Point(3, 2), headPosition, "After move() from initial RIGHT direction, head position should be (3, 2) where food is located");
        assertEquals(1, score, "Score should be 1 as snake ate food after move()");
        assertEquals(3, snakeLength, "Snake length should grow to 3 as snake ate food after move()");
        assertFalse(gameOver, "Game should continue, gameOver should be false after move() where food is eaten");

        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, clears food; no collision so game continues
    }
}