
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
        // Execute the main method, which creates a game, performs moves, etc., and exits naturally
        Main.main(new String[]{});
        // Verify no exceptions are thrown, no static or instance modifications, etc., implicitly verified by the absence of error logs in a real-world scenario
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify initial condition
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(2, game.getHeadPosition().x); // Middle column on a 5x5 grid is 2
        assertEquals(2, game.getHeadPosition().y); // Middle row on a 5x5 grid is 2
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Attempt to change direction to the opposite side
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction must remain RIGHT

        // Perform move and verify expected outcome
        game.move();
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(3, game.getHeadPosition().x); // Head should move 1 column to the right (from 2,2 to 3,2)
        assertEquals(2, game.getHeadPosition().y);
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Verify initial condition
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(2, game.getHeadPosition().x); // Middle column on a 5x5 grid is 2
        assertEquals(2, game.getHeadPosition().y); // Middle row on a 5x5 grid is 2
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertNull(game.food);

        // Place food at the point in front of the snake's head after first move (from (2,2) RIGHT towards (3,2))
        game.setFoodPosition(3, 2);

        // Verify food is properly set
        assertNotNull(game.food);
        assertEquals(Main.Point.class, game.food.getClass());
        assertEquals(3, game.food.x);
        assertEquals(2, game.food.y);

        // Perform move and verify expected consumption and growth
        game.move();
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(3, game.getHeadPosition().x); // Head should move 1 column to the right (from 2,2 to 3,2, which is food position)
        assertEquals(2, game.getHeadPosition().y);
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(1, game.getScore()); // Score incremented by 1 after consuming food at new head position
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
        assertNull(game.food); // Food consumed

        // Additional move with no food at new head position
        game.move();
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(4, game.getHeadPosition().x); // Head should continue moving right (from 3,2 to 4,2, which is outside food but on grid)
        assertEquals(2, game.getHeadPosition().y);
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(1, game.getScore()); // Score did not increment because new head position had no food (tail is removed so size back to 3-1)
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}