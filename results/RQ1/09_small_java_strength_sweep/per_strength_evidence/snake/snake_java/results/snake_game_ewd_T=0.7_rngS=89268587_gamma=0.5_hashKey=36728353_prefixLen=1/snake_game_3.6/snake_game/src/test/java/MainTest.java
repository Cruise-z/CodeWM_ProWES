import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[]{});
        // No exception is expected, and no external IO or state change is expected.
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // No-op since current direction is RIGHT
        snakeGame.move(); // Move to (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3, 2)
        snakeGame.move(); // Move to (3, 2) and consume food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2)
        snakeGame.move(); // Move to (5, 2) - Out of bounds

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // Subsequent move() calls should do nothing
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, 1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 1)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 0)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 0)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3, 1) - Self collision

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // Subsequent move() calls should do nothing
    }

    @Test
    public void testFoodOutOfBoundException() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> snakeGame.setFoodPosition(5, 5)
        );

        assertEquals("Food position is out of bounds", exception.getMessage());
    }

    @Test
    public void testFoodOverlappingSnakeException() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> snakeGame.setFoodPosition(3, 2) // Tail position (4, 3) is at (3, 2) on a default 5x5 grid
        );

        assertEquals("Food cannot overlap snake body", exception.getMessage());
    }
}