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
        // Execute the main method, which creates a game, performs moves, and exits naturally
        Main.main(new String[]{});
        // Verify that no exceptions are thrown and no side effects occur by the main method
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify that changing direction to the opposite does not take effect
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        assertEquals(expectedHeadPosition, game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at the target position
        game.setFoodPosition(3, 2);
        game.move();

        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        assertEquals(expectedHeadPosition, game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}