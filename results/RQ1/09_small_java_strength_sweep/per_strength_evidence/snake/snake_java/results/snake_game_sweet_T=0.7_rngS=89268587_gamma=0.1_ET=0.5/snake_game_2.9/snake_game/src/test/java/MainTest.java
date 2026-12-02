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
        // Execute the main method, which should run without exceptions
        Main.main(new String[]{});
        // No assertion needed as the main method should return normally without side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head at (2,2)
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction
        game.move(); // Move one step in the current direction (RIGHT)
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        game.move(); // Move one step RIGHT towards the food
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}