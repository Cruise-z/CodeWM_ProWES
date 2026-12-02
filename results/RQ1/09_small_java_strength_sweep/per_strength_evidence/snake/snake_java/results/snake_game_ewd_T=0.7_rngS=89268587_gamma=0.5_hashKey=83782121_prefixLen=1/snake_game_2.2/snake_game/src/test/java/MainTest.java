import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM
        String[] args = new String[]{};

        // Calls: A01 = public static void main(String[] args)
        Main.main(args);

        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2)");
        assertEquals(0, score, "Score should remain 0");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length should remain 2");

        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        game.setFoodPosition(3, 2);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        int snakeLength = game.getSnakeLength();
        boolean gameOver = game.isGameOver();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2)");
        assertEquals(1, score, "Score should increase to 1");
        assertEquals(3, snakeLength, "Snake length should increase to 3");
        assertFalse(gameOver, "Game should not be over");

        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
    }
}