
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
        // Execute the main method, which creates a game, performs moves, and verifies the game state
        Main.main(new String[]{});
        // Since main does not return anything and ensures no side effects, this assertion just checks for normal execution
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify that requesting the opposite direction is ignored
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        game.move(); // Move one step in the current direction (RIGHT)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at a specific position
        game.setFoodPosition(3, 2);

        // Verify that moving onto the food increases the score and grows the snake
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Place the snake near the wall
        game.reset();
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        game.move();
        game.move();
        game.move();

        // Verify that moving into the wall results in a game over
        game.move();
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Place the snake in a position where it collides with itself
        game.reset();
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.move();

        // Verify that moving into the snake's body results in a game over
        game.move();
        assertTrue(game.isGameOver());
    }

    @Test
    public void testReset() {
        // Place some state that is not initial
        game.setFoodPosition(3, 2);
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.move();

        // Verify that resetting brings the game back to the initial state
        game.reset();

        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(new Main.Point(1, 2), game.body.peekLast());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertNull(game.food);
        assertEquals(2, game.getSnakeLength());
    }
}