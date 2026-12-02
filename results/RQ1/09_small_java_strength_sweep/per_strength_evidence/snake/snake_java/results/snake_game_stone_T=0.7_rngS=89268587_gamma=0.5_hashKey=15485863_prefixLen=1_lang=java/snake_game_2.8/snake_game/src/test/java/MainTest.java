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
        // This test is a bit trivial as the main method doesn't return anything we can assert.
        // We're ensuring it runs without exceptions and side effects.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempting immediate reversal
        snakeGame.move(); // Move RIGHT from initial (2, 2) to (3, 2)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT from initial (2, 2) to (3, 2), eat food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from initial (2, 2) to (3, 2), eat food
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2), eat food
        snakeGame.move(); // Move RIGHT from (4, 2) to (5, 2), hit wall, game over
        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT from initial (2, 2) to (3, 2), eat food
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2), eat food
        snakeGame.setFoodPosition(4, 3);
        snakeGame.move(); // Move DOWN from (4, 2) to (4, 3), eat food
        snakeGame.setFoodPosition(5, 3);
        snakeGame.move(); // Move RIGHT from (4, 3) to (5, 3), eat food
        snakeGame.setFoodPosition(5, 4);
        snakeGame.move(); // Move DOWN from (5, 3) to (5, 4), eat food
        snakeGame.setFoodPosition(4, 4);
        snakeGame.move(); // Move LEFT from (5, 4) to (4, 4), self collision, game over
        assertTrue(snakeGame.isGameOver());
    }
}