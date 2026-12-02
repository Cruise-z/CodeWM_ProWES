
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // Execute the main method, which should run without exceptions
        Main.main(new String[]{});
        // No specific assertions needed here, just ensuring it runs without issues
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: head at (2,2), direction RIGHT, length 2
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Attempt to reverse direction to LEFT
        game.changeDirection(Main.Direction.LEFT);
        // Direction should remain RIGHT
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move one step in RIGHT direction
        game.move();
        // Head should now be at (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // Score, game over state, and length should remain unchanged
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Set food at position (3,2)
        game.setFoodPosition(3, 2);

        // Initial state: head at (2,2), direction RIGHT, length 2
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Move one step in RIGHT direction to eat the food at (3,2)
        game.move();
        // Head should now be at (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // Score should increase to 1, length should increase to 3, game over should remain false
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}