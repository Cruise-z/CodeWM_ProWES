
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

        // Attempt to change direction to LEFT (opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Verify direction remains RIGHT and no move occurs
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Move one step in the current direction (RIGHT)
        game.move();

        // Verify updated state
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Verify initial state
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Verify food is set correctly
        assertNotNull(game.food);
        assertEquals(new Main.Point(3, 2), game.food);

        // Move one step in the current direction (RIGHT)
        game.move();

        // Verify updated state after eating food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}