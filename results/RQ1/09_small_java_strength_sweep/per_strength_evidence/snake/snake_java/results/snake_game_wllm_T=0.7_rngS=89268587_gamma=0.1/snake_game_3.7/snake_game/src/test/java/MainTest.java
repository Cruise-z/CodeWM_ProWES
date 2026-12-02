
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
        // Verify that the main method does not leave any persistent global state that affects tests
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify initial state
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Attempt to change direction to LEFT (immediate reversal), which should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move one step to ensure that the direction remains RIGHT and the head moves correctly
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at position (3, 2)
        game.setFoodPosition(3, 2);

        // Verify initial state before move
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertNotNull(game.food);
        assertEquals(new Main.Point(3, 2), game.food);

        // Move one step to eat the food at (3, 2)
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
        assertNull(game.food);
    }
}