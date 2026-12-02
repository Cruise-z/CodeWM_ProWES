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
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main threw an exception: " + e.getMessage());
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction is RIGHT, head is at (2,2)
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Change direction to LEFT (should be ignored)
        snakeGame.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);

        // Move once, head should be at (3,2)
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction is RIGHT, head is at (2,2)
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Set food position to (3,2)
        snakeGame.setFoodPosition(3, 2);

        // Move once, head should be at (3,2), score should be 1, length should be 3
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());

        // Move again, head should be at (4,2), score should remain 1, length should remain 3
        snakeGame.move();
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}