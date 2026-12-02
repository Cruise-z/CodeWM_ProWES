
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import java.util.Deque;
import java.util.LinkedList;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No assertions needed as per design; just ensuring it runs without exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Point.class, game.getHeadPosition().getClass(), "Initial head position should be of type Point");

        // Verify initial state
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initially game should not be over");
        assertEquals(2, game.getSnakeLength(), "Initial length of the snake should be 2");

        // Ignore immediate reversal
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());

        // Move in current direction (RIGHT)
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Point.class, game.getHeadPosition().getClass(), "Head position should be of type Point");
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore(), "Score should remain 0");
        assertFalse(game.isGameOver(), "After move game should continue");
        assertEquals(2, game.getSnakeLength(), "After move length of the snake should remain 2");
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Point.class, game.getHeadPosition().getClass(), "Initial head position should be of type Point");

        // Verify initial state
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initially game should not be over");
        assertEquals(2, game.getSnakeLength(), "Initial length of the snake should be 2");

        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Move in current direction (RIGHT)
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Point.class, game.getHeadPosition().getClass(), "Head position should be of type Point");
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(1, game.getScore(), "Score after consumption should be 1");
        assertFalse(game.isGameOver(), "After move game should continue");
        assertEquals(3, game.getSnakeLength(), "After consumption length of the snake should increase by 1");
    }
}