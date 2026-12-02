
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
        // No specific assertions needed here, just ensuring it runs without issues
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: head at (2,2), direction RIGHT, length 2
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        game.move(); // Move one step to the right

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move one step to the right into the food

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        game.changeDirection(Main.Direction.UP);
        game.move(); // Move up to (2,1)
        game.move(); // Move up to (2,0)
        game.move(); // Move up to (2,-1)
        game.move(); // Move up to (2,-2), triggering wall collision

        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Move right to (3,2)
        game.move(); // Move right to (4,2)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Move down to (4,3)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // Move left to (3,3)
        game.changeDirection(Main.Direction.UP);
        game.move(); // Move up to (3,2), triggering self collision

        assertTrue(game.isGameOver());
    }
}