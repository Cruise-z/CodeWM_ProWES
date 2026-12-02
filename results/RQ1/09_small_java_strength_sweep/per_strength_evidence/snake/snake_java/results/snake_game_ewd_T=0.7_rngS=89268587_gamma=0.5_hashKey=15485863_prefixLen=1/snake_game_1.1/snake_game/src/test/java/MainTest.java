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
        // It simply runs the main method to ensure it doesn't throw exceptions or cause side effects.
        Main.main(new String[]{});
        assertTrue(true, "Main.main should return normally without throwing any exceptions.");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction immediately
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT onto food, consume food, score++, length++

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move RIGHT from initial position (2, 2)
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2)
        snakeGame.move(); // Move to (5, 2), which is out of bounds

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move RIGHT from initial position (2, 2)
        snakeGame.move(); // Move to (3, 2)
        snakeGame.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        snakeGame.move(); // Move to (3, 3)
        snakeGame.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        snakeGame.move(); // Move to (2, 3)
        snakeGame.changeDirection(Main.Direction.UP); // Change direction to UP
        snakeGame.move(); // Move to (2, 2), which collides with the tail

        assertTrue(snakeGame.isGameOver());
    }
}