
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

        // Move in the current direction (RIGHT)
        game.move();

        // Verify the head has moved to (3, 2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Verify food is placed correctly
        assertNotNull(game.food);
        assertEquals(new Main.Point(3, 2), game.food);

        // Verify initial state before move
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Move in the current direction (RIGHT), which should result in eating the food at (3, 2)
        game.move();

        // Verify the head has moved to (3, 2) where the food is located
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());

        // Verify score and length have increased
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());

        // Verify food is removed after consumption
        assertNull(game.food);
    }
}