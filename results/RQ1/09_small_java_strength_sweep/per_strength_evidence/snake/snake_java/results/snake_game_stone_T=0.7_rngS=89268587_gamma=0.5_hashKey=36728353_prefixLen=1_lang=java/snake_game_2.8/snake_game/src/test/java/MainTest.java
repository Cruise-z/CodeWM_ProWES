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
        snakeGame.move(); // Move RIGHT

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT into the food

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2)
        snakeGame.move(); // Move to (5, 2), out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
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
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, 0)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (4, 1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (3, 1), collides with body

        assertTrue(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(1, snakeGame.getHeadPosition().y);
    }
}