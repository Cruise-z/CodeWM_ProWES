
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
        game.move(); // Move RIGHT to (3,2)

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: head at (2,2), direction RIGHT, length 2
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move(); // Move RIGHT to (3,2) and consume food

        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Initial state: head at (2,2), direction RIGHT, length 2
        game.changeDirection(Main.Direction.RIGHT); // Move RIGHT to (3,2)
        game.move();
        game.changeDirection(Main.Direction.RIGHT); // Move RIGHT to (4,2)
        game.move();
        game.changeDirection(Main.Direction.RIGHT); // Attempt to move RIGHT to (5,2) out of bounds
        game.move();

        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Initial state: head at (2,2), direction RIGHT, length 2
        game.changeDirection(Main.Direction.DOWN); // Move DOWN to (2,3)
        game.move();
        game.changeDirection(Main.Direction.LEFT); // Move LEFT to (1,3)
        game.move();
        game.changeDirection(Main.Direction.UP); // Move UP to (1,2)
        game.move();
        game.changeDirection(Main.Direction.RIGHT); // Move RIGHT to (2,2) colliding with body
        game.move();

        assertTrue(game.isGameOver());
    }
}