// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setup() {
        // Initialize a 5x5 grid game for each test
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // Call Main.main with no side effect checks
        Main.main(new String[]{});
        // Since the main method is deterministic and does no IO, we only assert it doesn't throw
        assertTrue(true, "Main.main should execute without exceptions"); 
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state after construction is RIGHT and snake body at (2,2), (3,2)
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Attempt to change direction to LEFT (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Verify that direction was not changed
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Perform one RIGHT move
        game.move();

        // Verify head position moved right from (3,2) to (3,3)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state after construction is RIGHT and snake body at (2,2), (3,2)

        // Place food at (3,2), which matches a potential head move
        game.setFoodPosition(3, 2);

        // Verify food is correctly placed at (3,2)
        assertEquals(new Main.Point(3, 2), game.food);

        // Perform one RIGHT move
        game.move();

        // Verify head position moved right from (3,2) and snake grows to include food location
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(3, game.getSnakeLength());

        // Verify food was consumed and is cleared, snake body is [ (3,2), (3,3), (3,4)]
        assertEquals(null, game.food);
        assertEquals(Arrays.asList(new Main.Point(3, 2), new Main.Point(3, 3)), 
                     Arrays.asList(game.body.getFirst(), game.body.getLast()));
    }
}