
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import java.util.Deque;
import java.util.LinkedList;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Call the main method, which should run without exceptions or side effects
        Main.main(new String[] {});
        // No assertions needed as the main method should simply execute without errors
    }

    @Test
    void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Current head position should be (2, 2), direction RIGHT
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(false, game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());

        // Trying to change direction to LEFT which is the reverse of the current direction RIGHT
        game.changeDirection(Main.Direction.LEFT);
        // Direction should remain RIGHT because the request was ignored
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move the snake in its current direction RIGHT
        game.move();
        // Head should now be at (3, 2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // No collisions should have happened, so the game should continue
        assertFalse(game.isGameOver());
        // No food was at the new head position, so score should remain at 0 and length at 2
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Current head position should be (2, 2), direction RIGHT
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(false, game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());

        // Place food at (3, 2), one position ahead in the current direction RIGHT
        game.setFoodPosition(3, 2);

        // Move the snake in its current direction RIGHT onto the food at (3, 2)
        game.move();
        // Head should now be at (3, 2), on top of the eaten food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // Food should have been eaten, so score should be 1 and length should increase by 1 to 3
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        // No collisions should have happened, so the game should continue
        assertFalse(game.isGameOver());
    }
}