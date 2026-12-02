import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);

        // Calls: 
        // A07 changeDirection(Main.Direction.LEFT);
        // A08 move();
        // A04 getHeadPosition();
        // A05 getScore();
        // A06 isGameOver();
        // A14 getSnakeLength();
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move();

        // Expected: 
        // getHeadPosition() returns new Main.Point(3, 2);
        // getScore() returns 0;
        // isGameOver() returns false;
        // getSnakeLength() returns 2;
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT, length=2;
        // A07 ignores immediate reversal LEFT;
        // A08 moves RIGHT to (3,2);
        // no food or collision;
        // score unchanged;
        // length unchanged;
        // game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);

        // Calls: 
        // A09 setFoodPosition(3, 2);
        // A08 move();
        // A04 getHeadPosition();
        // A05 getScore();
        // A14 getSnakeLength();
        // A06 isGameOver();
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();

        // Expected: 
        // getHeadPosition() returns new Main.Point(3, 2);
        // getScore() returns 1;
        // getSnakeLength() returns 3;
        // isGameOver() returns false;
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());

        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT;
        // setting food at (3,2) meets A09 preconditions;
        // A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food;
        // no collision so game continues
    }
}