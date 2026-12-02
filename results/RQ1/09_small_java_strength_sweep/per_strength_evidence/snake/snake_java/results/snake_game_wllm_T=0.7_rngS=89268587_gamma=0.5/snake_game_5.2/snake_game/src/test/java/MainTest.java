
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import java.util.Deque;
import java.util.LinkedList;

class MainTest {
    @Test
    void testMainEntrypoint() {
        // No assertions needed as per design; just checking for normal execution.
        Main.main(new String[]{});
    }

    @Test
    void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getHeadPosition().x, 2);  // Start in center
        assertEquals(game.getHeadPosition().y, 2);

        // Move right once
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 3);  // Head should be to the right now
        assertEquals(game.getHeadPosition().y, 2);

        // Ignore left (opposite of last move) then move again (still right)
        game.changeDirection(Main.Direction.LEFT);
        assertFalse(game.isGameOver());
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move right one more step
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 4);  // Head should be to the right now
        assertEquals(game.getHeadPosition().y, 2);

        // Verify score/length remain unchanged
        assertEquals(game.getScore(), 0);
        assertEquals(game.getSnakeLength(), 2);

        // Verify game hasn't been lost (yet) after moves
        assertFalse(game.isGameOver());
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getHeadPosition().x, 2);  // Start in center
        assertEquals(game.getHeadPosition().y, 2);

        // Place food at (2, 3), one below current head position, facing down initially
        game.changeDirection(Main.Direction.DOWN);

        // Place food at (2, 2), to the right of the current head position, facing right (default)
        game.setFoodPosition(3, 2);

        // Move right once
        assertEquals(game.getFood().x, 3);   // Food should be placed correctly
        assertEquals(game.getFood().y, 2);

        // Move right into food (head now occupies where food was originally, food cleared, snake grows)
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 3);   // Head should be to the right now
        assertEquals(game.getHeadPosition().y, 2);

        // Verify score increased and length
        assertEquals(game.getScore(), 1);   // One food item means one point gained
        assertEquals(game.getSnakeLength(), 2);   // Length increases with each eaten item (one here)
        assertFalse(game.isGameOver());   // No collisions yet; game shouldn't end
    }
}