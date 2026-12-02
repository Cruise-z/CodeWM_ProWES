import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

## src/test/java/MainTest.java
public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions: " + e.getMessage());
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, since current direction is RIGHT
        snakeGame.move(); // Move to (1, 0)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.getX());
        assertEquals(2, headPosition.getY());

        int score = snakeGame.getScore();
        assertFalse(snakeGame.isGameOver());
        int snakeLength = snakeGame.getSnakeLength();

        assertEquals(2, score);
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3, 2)
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0) and eat food

        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        int snakeLength = snakeGame.getSnakeLength();

        assertEquals(3, headPosition.getX());
        assertEquals(2, headPosition.getY());

        assertTrue(snakeGame.isGameOver() == false);
        assertEquals(3, score);
        assertEquals(3, snakeLength);
    }
}