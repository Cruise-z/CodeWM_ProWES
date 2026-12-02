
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
        game.move(); // Move one step to the right (from (2,2) to (3,2))
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        game.move(); // Move one step to the right (from (2,2) to (3,2)), should consume food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // Place food at (4,2)
        game.setFoodPosition(4, 2);
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Eat food at (3,2)
        game.move(); // Eat food at (4,2)
        game.move(); // Move right into wall
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Eat food at (3,2)
        game.move(); // Move right into body
        assertTrue(game.isGameOver());
    }

    @Test
    public void testReset() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Eat food at (3,2)
        game.reset(); // Reset the game

        // Verify initial state after reset
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}