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
        // Execute the main method, which creates a sample game and performs moves
        Main.main(new String[]{});

        // Verify that no exceptions are thrown and the main method terminates normally
        assertNotNull(game);
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify initial state
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to LEFT
        game.changeDirection(Main.Direction.LEFT);

        // Verify direction remains RIGHT and change is ignored
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Perform a move and verify expected state
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at the expected position the snake will move into
        game.setFoodPosition(3, 2);

        // Verify initial state
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Perform a move and verify expected state: snake should consume food
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}