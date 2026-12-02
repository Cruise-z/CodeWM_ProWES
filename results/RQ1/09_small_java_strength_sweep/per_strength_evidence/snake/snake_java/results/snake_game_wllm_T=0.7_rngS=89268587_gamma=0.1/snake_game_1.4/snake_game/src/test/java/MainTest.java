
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
        // Since the main method does not return anything and does not modify any persistent global state,
        // we just verify that it completes successfully.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initially, the snake is facing RIGHT and located at (2,2), (1,2).
        game.changeDirection(Main.Direction.LEFT); // Requesting LEFT, which is an immediate reversal.
        game.move(); // Move should proceed in the original RIGHT direction.
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2) on a 5x5 grid.
        game.setFoodPosition(3, 2);
        game.move(); // Move RIGHT to (3,2), consuming food.
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}