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
        snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
        snakeGame.move();
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        Main.Point actualHeadPosition = snakeGame.getHeadPosition();
        int expectedScore = 0;
        int expectedLength = 2;
        boolean expectedGameOver = false;
        assertEquals(expectedHeadPosition.x, actualHeadPosition.x);
        assertEquals(expectedHeadPosition.y, actualHeadPosition.y);
        assertEquals(expectedScore, snakeGame.getScore());
        assertEquals(expectedLength, snakeGame.getSnakeLength());
        assertEquals(expectedGameOver, snakeGame.isGameOver());
        // Derived: Initial head=(2,2), direction=RIGHT, length=2; A07 ignores LEFT; A08 moves to (3,2); no food, no collision, unchanged score, unchanged length, ongoing game
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        snakeGame.move();
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        Main.Point actualHeadPosition = snakeGame.getHeadPosition();
        int expectedScore = 1;
        int expectedLength = 3;
        boolean expectedGameOver = false;
        assertEquals(expectedHeadPosition.x, actualHeadPosition.x);
        assertEquals(expectedHeadPosition.y, actualHeadPosition.y);
        assertEquals(expectedScore, snakeGame.getScore());
        assertEquals(expectedLength, snakeGame.getSnakeLength());
        assertEquals(expectedGameOver, snakeGame.isGameOver());
        // Derived: Initial head=(2,2), direction=RIGHT; A09 places food at (3,2); A08 move to (3,2), eats food, increments score to 1, grows by 1, ongoing game
    }

}