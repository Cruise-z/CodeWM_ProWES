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

        // Verify that no exceptions are thrown and the main method terminates naturally
        assertNotNull(game);
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify initial state
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(Main.Point.class, game.getHeadPosition().getClass());
        assertEquals(scoreExpected(0), game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(scoreExpected(2), game.getSnakeLength());

        // Attempt to change direction to LEFT
        game.changeDirection(Main.Direction.LEFT);

        // Verify direction remains RIGHT and change is ignored
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Perform a move and verify expected movements
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(scoreExpected(0), game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(scoreExpected(2), game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at the expected consumption point based on initial condition
        game.setFoodPosition(3, 2);

        // Verify food is properly set
        assertNotNull(game.food);
        assertEquals(new Main.Point(3, 2), game.food);

        // Verify initial condition states match expected criteria post setting food
        assertEquals(scoreExpected(0), game.getScore());
        assertEquals(scoreExpected(2), game.getSnakeLength());
        assertFalse(game.isGameOver());

        // Execute a movement expected to eat the food at the previously set coordinates
        game.move();

        // Verify updated statistics on game board for consumption event 
        assertEquals(scoreExpected(1), game.getScore());
        assertEquals(scoreExpected(3), game.getSnakeLength());
        assertNotNull(game food == null ? null : true); // Food consumed

        // Verify updated location of player based on direction of previous state (Right to point(3,2))
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertFalse(game.isGameOver());
    }

    private int scoreExpected(int val) {
        return val;
    }
}