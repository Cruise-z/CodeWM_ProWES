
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
        // No exception should be thrown and no external IO should occur
        Main.main(new String[]{});
        // No need to assert anything here since main does not return anything and should not modify global state
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head at (2,2)
        game.changeDirection(Main.Direction.LEFT); // Requesting LEFT should be ignored
        game.move(); // Move should proceed RIGHT to (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        game.move(); // Move RIGHT to (3,2), consume food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}