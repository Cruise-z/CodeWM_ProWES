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
        // we just need to ensure it runs without exceptions.
    }

    @Test
    public void testDirectionReversalIgnored() {
        game.changeDirection(Main.Direction.LEFT); // Requesting LEFT when current direction is RIGHT
        game.move(); // Move should proceed in RIGHT direction
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        game.setFoodPosition(3, 2); // Place food at (3, 2)
        game.move(); // Move should consume food at (3, 2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}