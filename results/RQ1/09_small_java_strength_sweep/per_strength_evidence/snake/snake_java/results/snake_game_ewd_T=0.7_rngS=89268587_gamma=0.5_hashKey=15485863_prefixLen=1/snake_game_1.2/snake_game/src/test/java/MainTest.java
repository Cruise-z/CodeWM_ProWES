import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test is a bit trivial as the main method doesn't return anything and performs no checks.
        // We ensure it runs without exceptions.
        Main.main(new String[]{});
        assertTrue(true, "Main.main should return normally without throwing exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: head at (2, 2), direction RIGHT, length 2
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Attempt to change direction to LEFT (immediate reversal, should be ignored)
        snakeGame.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);

        // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: head at (2, 2), direction RIGHT, length 2
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());

        // Set food at (3, 2)
        snakeGame.setFoodPosition(3, 2);
        assertNotNull(snakeGame.food);
        assertEquals(new Main.Point(3, 2), snakeGame.food);

        // Move RIGHT onto food, consume food, score++, length++
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Move RIGHT to (3, 2), then RIGHT again to (4, 2), then RIGHT again to (5, 2) which is out of bounds
        snakeGame.move(); // (2, 2) -> (3, 2)
        snakeGame.move(); // (3, 2) -> (4, 2)
        snakeGame.move(); // (4, 2) -> (5, 2)

        assertTrue(snakeGame.isGameOver());
        assertEquals(new Main.Point(5, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        // Create a state where the snake can collide with itself
        snakeGame.move(); // (2, 2) -> (3, 2)
        snakeGame.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        snakeGame.move(); // (3, 2) -> (3, 3)
        snakeGame.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        snakeGame.move(); // (3, 3) -> (2, 3)
        snakeGame.changeDirection(Main.Direction.UP); // Change direction to UP
        snakeGame.move(); // (2, 3) -> (2, 2)

        assertTrue(snakeGame.isGameOver());
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertEquals(4, snakeGame.getSnakeLength());
    }

    @Test
    public void testReset() {
        // Move RIGHT to (3, 2), then set food at (3, 2), move RIGHT again to consume food
        snakeGame.move(); // (2, 2) -> (3, 2)
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // (3, 2) -> (3, 2) (consumes food)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());

        // Reset the game
        snakeGame.reset();

        // Check initial state after reset
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertNull(snakeGame.food);
    }
}