
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01: Test that Main.main returns normally without side effects
        Main.main(new String[]{}); // No exception should be thrown
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A07: Requesting LEFT is ignored
        game.changeDirection(Main.Direction.LEFT);
        // A08: Move the snake
        game.move();
        // A04: Check head position, A05: Check score, A06: Check game over, A14: Check snake length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02: Create a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09: Set food at position (3, 2)
        game.setFoodPosition(3, 2);
        // A08: Move the snake
        game.move();
        // A04: Check head position, A05: Check score, A06: Check game over, A14: Check snake length
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}