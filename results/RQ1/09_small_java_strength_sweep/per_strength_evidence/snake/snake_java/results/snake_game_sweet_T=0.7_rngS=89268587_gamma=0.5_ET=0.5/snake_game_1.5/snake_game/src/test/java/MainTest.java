import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Call the main method, which should run without exceptions
        Main.main(new String[]{});
        // No assertions needed as the main method should simply run and exit normally
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Actions: Attempt to change direction to LEFT (opposite of default RIGHT)
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        // Assertions: Check the head position, score, game over status, and length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Actions: Set food position and move the snake to consume food
        game.setFoodPosition(3, 2);
        game.move();

        // Assertions: Check the head position, score, game over status, and length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}