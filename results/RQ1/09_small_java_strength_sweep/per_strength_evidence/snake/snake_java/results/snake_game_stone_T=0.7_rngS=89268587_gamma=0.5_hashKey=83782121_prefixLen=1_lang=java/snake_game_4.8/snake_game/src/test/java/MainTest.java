import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM; call Main.main with empty args {}
        String[] args = new String[]{};
        // Calls: A01 = public static void main(String[] args) with args = new String[]{}
        Main.main(args);
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // No explicit assert needed for main entry, it must simply return normally
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        snakeGame.changeDirection(Main.Direction.LEFT); // No-op since direction=DOWN is opposite
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        boolean gameOver = snakeGame.isGameOver();
        int snakeLength = snakeGame.getSnakeLength();
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        snakeGame.move();
        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        int snakeLength = snakeGame.getSnakeLength();
        boolean gameOver = snakeGame.isGameOver();
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(1, score);
        assertEquals(3, snakeLength);
        assertFalse(gameOver);
    }
}