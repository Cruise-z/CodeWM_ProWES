import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The entry point Main.main should return normally without side effects
        Main.main(new String[]{});
        // No assertion needed as the test passes if the method returns without error
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, direction stays RIGHT
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3,2)
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2) and consume food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Already RIGHT
        snakeGame.move(); // Move to (3,2)
        snakeGame.move(); // Move to (4,2)
        snakeGame.move(); // Move to (5,2) - wall collision

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // No effect after game over
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Already RIGHT
        snakeGame.move(); // Move to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2,2) - self collision

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // No effect after game over
    }

    @Test
    public void testReset() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Already RIGHT
        snakeGame.move(); // Move to (3,2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move to (4,2) and consume food

        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
    }
}