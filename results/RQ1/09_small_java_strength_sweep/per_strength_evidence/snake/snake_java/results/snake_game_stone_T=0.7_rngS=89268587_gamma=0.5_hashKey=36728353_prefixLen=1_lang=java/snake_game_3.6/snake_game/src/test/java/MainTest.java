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
        // The entry point Main.main should return normally without external IO or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Immediate reversal ignored
        snakeGame.move(); // Move right from initial position (2,2) to (3,2)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3,2)
        snakeGame.move(); // Move right from initial position (2,2) to (3,2) and consume food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.move(); // Move to (4,2)
        snakeGame.move(); // Move to (5,2) - wall collision
        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.canChangeDirection(Main.Direction.LEFT));
        assertFalse(snakeGame.canChangeDirection(Main.Direction.RIGHT));
        assertFalse(snakeGame.canChangeDirection(Main.Direction.UP));
        assertFalse(snakeGame.canChangeDirection(Main.Direction.DOWN));
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3,1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2,1)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2,0)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,0)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4,0) - no collision yet
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (4,1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (3,1) - self collision
        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.canChangeDirection(Main.Direction.LEFT));
        assertFalse(snakeGame.canChangeDirection(Main.Direction.RIGHT));
        assertFalse(snakeGame.canChangeDirection(Main.Direction.UP));
        assertFalse(snakeGame.canChangeDirection(Main.Direction.DOWN));
    }
}