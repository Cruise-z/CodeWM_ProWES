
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
        // Initially, the snake's direction is RIGHT.
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Requesting to change direction to LEFT should be ignored.
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move the snake once, which should go RIGHT.
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at position (3, 2).
        game.setFoodPosition(3, 2);

        // Move the snake once, which should go RIGHT and land on the food.
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // Place the snake near the right wall.
        game.reset();
        game.body.clear();
        game.body.addFirst(new Main.Point(4, 2)); // Head close to the right wall
        game.body.addLast(new Main.Point(3, 2));

        // Move the snake right into the wall.
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(new Main.Point(4, 2), game.getHeadPosition()); // Head position should remain unchanged
    }

    @Test
    public void testSelfCollision() {
        // Place the snake in a position where it can collide with itself.
        game.reset();
        game.body.clear();
        game.body.addFirst(new Main.Point(3, 2)); // Head
        game.body.addLast(new Main.Point(2, 2)); // Middle
        game.body.addLast(new Main.Point(1, 2)); // Tail

        // Change direction to LEFT and move the snake to collide with itself.
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(new Main.Point(2, 2), game.getHeadPosition()); // Head position should remain unchanged
    }

    @Test
    public void testReset() {
        // Place some food and move the snake to consume it.
        game.setFoodPosition(3, 2);
        game.move();

        // Verify that the snake has grown and the score has increased.
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());

        // Reset the game.
        game.reset();

        // Verify that the game state has been reset to the initial state.
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        assertNull(game.food);
    }
}