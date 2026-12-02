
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

        // Trying to change direction to LEFT which is the reverse of RIGHT, so it should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction remains RIGHT

        // Move the snake
        game.move();
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should now be at (3, 2)
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Current head position should be (2, 2), direction RIGHT
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(false, game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertEquals(game.getFoodPosition().x, 3); // Food should be placed correctly at (3, 2)
        assertEquals(game.getFoodPosition().y, 2);

        // Move the snake to the right into food position at (3, 2)
        game.move();
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should now be at (3, 2)
        assertEquals(1, game.getScore()); // Score incremented by 1 after eating food
        assertEquals(null, game.getFoodPosition()); // Food should be cleared after consumption
        assertEquals(3, game.getSnakeLength()); // Length increased by 1 after eating food
    }
}