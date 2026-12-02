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

        assertEquals(expectedHeadPosition.x, actualHeadPosition.x, "Expected x coordinate of head position");
        assertEquals(expectedHeadPosition.y, actualHeadPosition.y, "Expected y coordinate of head position");
        assertEquals(0, snakeGame.getScore(), "Expected score after one valid move with no food consumption");
        assertFalse(snakeGame.isGameOver(), "Expected game not to be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Expected snake length after one valid move with no food consumption");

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

        assertEquals(expectedHeadPosition.x, actualHeadPosition.x, "Expected x coordinate of head position after eating food");
        assertEquals(expectedHeadPosition.y, actualHeadPosition.y, "Expected y coordinate of head position after eating food");
        assertEquals(1, snakeGame.getScore(), "Expected score to be incremented by 1");
        assertFalse(snakeGame.isGameOver(), "Expected game not to be over after eating food");
        assertEquals(3, snakeGame.getSnakeLength(), "Expected snake length increased after eating food by 1");
    }
}