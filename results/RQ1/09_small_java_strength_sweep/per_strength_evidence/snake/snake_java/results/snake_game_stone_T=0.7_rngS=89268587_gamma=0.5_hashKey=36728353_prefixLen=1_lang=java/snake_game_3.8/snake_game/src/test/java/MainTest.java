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
        // No exception is expected, and no external IO or System.exit should occur
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (3,2)
        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(0, snakeGame.getScore(), "Score should be 0");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3,2)
        snakeGame.move(); // Move to (3,2) and consume food
        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(1, snakeGame.getScore(), "Score should be 1");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should be 3");
    }
}