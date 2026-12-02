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
        // This test checks that Main.main runs without exceptions or side effects
        Main.main(new String[]{});
        // No assertion needed as the main method does not return any value or modify any global state
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head=(2,2), length=2
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Attempt to change direction to LEFT (immediate reversal, should be ignored)
        snakeGame.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, snakeGame.direction); // Direction should remain RIGHT

        // Move once, head should move to (3,2)
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction=RIGHT, head=(2,2), length=2
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Place food at (3,2)
        snakeGame.setFoodPosition(3, 2);

        // Move once, head should move to (3,2) and consume food
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength()); // Length should increase by 1 after eating food
    }
}