import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
            fail("Main.main should not throw any exceptions", e);
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (1, 0)

        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        boolean gameOver = snakeGame.isGameOver();
        int snakeLength = snakeGame.getSnakeLength();

        assertEquals(3, headPosition.getX());
        assertEquals(2, headPosition.getY()); // Initial position (2,2), moved right twice
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3, 2)
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0), eat food

        Main.Point headPosition = snakeGame.getHeadPosition();
        int score = snakeGame.getScore();
        int snakeLength = snakeGame.getSnakeLength();
        boolean gameOver = snakeGame.isGameOver();

        assertEquals(3, headPosition.getX());
        assertEquals(2, headPosition.getY()); // Snake consumes food and stops here
        assertEquals(1, score);
        assertFalse(gameOver);
        assertEquals(3, snakeLength); // Length increased
    }
}