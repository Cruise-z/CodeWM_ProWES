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
        // We can only verify that it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored as it's opposite to the initial direction (RIGHT)
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4, 2)
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2), consume food at (4, 2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.reset();
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2), consume food at (4, 2)
        snakeGame.move(); // Move RIGHT from (4, 2) to (5, 2), hit wall (out of bounds)

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.reset();
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2), consume food at (4, 2)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT from (4, 2) back to (3, 2), hit self (body)

        assertTrue(snakeGame.isGameOver());
    }
}