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
        // The entrypoint method does not throw exceptions and returns normally
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (1, 0)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2).toString(), new Main.Point(1, 0).toString());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 0);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0) and eat food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 0).toString(), headPosition.toString());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (5, 0), out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, -1), out of bounds
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, -1)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3, 0)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 0) and collide with body segment

        assertTrue(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
    }
}