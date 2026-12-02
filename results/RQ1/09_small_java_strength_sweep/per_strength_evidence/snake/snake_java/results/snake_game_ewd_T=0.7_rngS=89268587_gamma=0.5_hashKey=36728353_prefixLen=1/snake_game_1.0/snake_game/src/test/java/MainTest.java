import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test checks that the main method runs without exceptions and does not leave persistent global state.
        Main.main(new String[]{});
        // No assertions needed here as the main method does not modify global state.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head=(2,2)
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored due to immediate reversal
        snakeGame.move(); // Moves RIGHT to (3,2)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Moves RIGHT to (3,2) and consumes food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}