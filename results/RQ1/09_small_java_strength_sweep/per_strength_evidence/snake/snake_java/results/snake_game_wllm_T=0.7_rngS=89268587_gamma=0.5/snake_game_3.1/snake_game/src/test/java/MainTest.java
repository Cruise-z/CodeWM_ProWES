
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01: Test that Main.main returns normally without side effects
        Main.main(new String[]{});
        // No assertion needed as the method should return without exceptions or side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02, A07, A08, A04, A05, A06, A14: Test that immediate reversal direction is ignored
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02, A09, A08, A04, A05, A14, A06: Test that food consumption increases score and length
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3, 2)
        game.move(); // Move right into food at (3, 2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(1, game.getScore()); // Score should be 1
        assertEquals(3, game.getSnakeLength()); // Length should be 3
        assertFalse(game.isGameOver());
    }
}