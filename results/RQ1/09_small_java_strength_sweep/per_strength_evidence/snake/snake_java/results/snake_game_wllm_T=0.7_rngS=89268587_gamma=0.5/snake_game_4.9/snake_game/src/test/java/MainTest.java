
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
        assertEquals(game.getHeadPosition().x, 2);  // Head starts at (2, 2)
        assertEquals(game.getHeadPosition().y, 2);

        // Trying to reverse direction immediately is ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move right normally, head position should be updated
        game.move();
        assertEquals(game.getHeadPosition().x, 3);  // Head moves to (3, 2)
        assertEquals(game.getHeadPosition().y, 2);

        assertEquals(game.getScore(), 0);
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 2);   // No changes to initial snake length
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getHeadPosition().x, 2);   // Head starts at (2, 2)
        assertEquals(game.getHeadPosition().y, 2);

        // Place food at (4, 2)
        game.setFoodPosition(4, 2);

        // Move right three times to land on food at (4, 2)
        for (int i = 0; i < 2; i++) {
            game.changeDirection(Main.Direction.RIGHT);
            game.move();
        }
        assertEquals(game.getHeadPosition().x, 4);   // Head moves to (4, 2)
        assertEquals(game.getHeadPosition().y, 2);

        // Move again to consume food at (4, 2)
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(game.getHeadPosition().x, 4);   // Head stays at (4, 2)
        assertEquals(game.getHeadPosition().y, 2);

        assertEquals(game.getScore(), 1);   // Score incremented by 1 for consuming food
        assertEquals(game.getSnakeLength(), 3);   // Snake grows by 1 for consuming food
        assertFalse(game.isGameOver());
    }
}