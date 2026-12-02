
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // A01: Ensure main() returns without exceptions or side effects
        Main.main(new String[]{});
        // No assertions needed as the method should simply execute without errors
    }

    @Test
    void testDirectionReversalIgnored() {
        // A02: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A04: Initial head position should be at (2, 2)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        // A02: Initial direction should be RIGHT
        assertEquals(Main.Direction.RIGHT, game.direction);
        // A02: Initial length of the snake should be 2
        assertEquals(2, game.getSnakeLength());
        // A02: Initial score should be 0
        assertEquals(0, game.getScore());
        // A02: Initial gameOver should be false
        assertFalse(game.isGameOver());

        // A07: Attempt to change direction to LEFT which is the immediate opposite of RIGHT
        game.changeDirection(Main.Direction.LEFT);
        // A02: The direction should remain RIGHT and NOT changed to LEFT
        assertEquals(Main.Direction.RIGHT, game.direction);
        // A02: The snake should have no gameOver condition
        assertFalse(game.isGameOver());

        // A08: Make a move
        game.move();
        // A04: The snake should have moved to the right (from (2, 2) to (3, 2))
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // A02: The snake should have no gameOver condition
        assertFalse(game.isGameOver());
        // A02: The length of the snake should remain 2
        assertEquals(2, game.getSnakeLength());
        // A02: The score should remain 0 since no food was consumed
        assertEquals(0, game.getScore());

        // A02: The snake should have no gameOver condition after a single move
        assertFalse(game.isGameOver());
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        // A02: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A02: Initial head position should be at (2, 2)
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        // A02: Initial direction should be RIGHT
        assertEquals(Main.Direction.RIGHT, game.direction);
        // A02: Initial length of the snake should be 2
        assertEquals(2, game.getSnakeLength());
        // A02: Initial score should be 0
        assertEquals(0, game.getScore());
        // A02: Initial gameOver should be false
        assertFalse(game.isGameOver());

        // A09: Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // A02: The snake should have no gameOver condition after placing food
        assertFalse(game.isGameOver());

        // A02: Make a move
        game.move();
        // A04: The snake should have moved to the right (from (2, 2) to (3, 2)), landing on food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        // A02: The snake should have no gameOver condition
        assertFalse(game.isGameOver());
        // A02: The length of the snake should increase by 1 (from 2 to 3)
        assertEquals(3, game.getSnakeLength());
        // A02: The score should increase by 1 (from 0 to 1)
        assertEquals(1, game.getScore());

        // A02: The snake should have no gameOver condition after a single move
        assertFalse(game.isGameOver());
    }
}