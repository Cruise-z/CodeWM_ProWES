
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
        // Execute the main method, which creates a game, performs moves, and uses assertions for verification
        Main.main(new String[]{});
        // Since main does not return anything and uses assertions for verification, we do not need to check return values
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify initial state
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(2, game.getHeadPosition().x); // Middle column on a 5x5 grid
        assertEquals(2, game.getHeadPosition().y); // Middle row on a 5x5 grid

        // Requesting an immediate reversal from RIGHT to LEFT
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        // Verify state after move attempt
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head moved to (3,2) instead of reversing back to (2,2)
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2) on the 5x5 grid
        game.setFoodPosition(3, 2);

        // Verify initial state before move
        assertNotNull(game.getFood());
        assertEquals(new Main.Point(3, 2), game.getFood());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Move the snake so that it lands on the food at (3,2)
        game.move();

        // Verify state after move and food consumption
        assertNotNull(game.getBody());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
        assertNull(game.getFood());
    }
}