import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // No exception should be thrown, and no external IO or System.exit should occur.
        Main.main(new String[]{});
        // Additional assertions can be added if needed to ensure no side effects.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initially, the direction is RIGHT by default.
        game.changeDirection(Main.Direction.LEFT); // This should be ignored.
        game.move(); // Move one step in the original direction (RIGHT).
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        game.setFoodPosition(3, 2); // Place food at (3, 2).
        game.move(); // Move one step in the original direction (RIGHT), which should land on the food.
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}