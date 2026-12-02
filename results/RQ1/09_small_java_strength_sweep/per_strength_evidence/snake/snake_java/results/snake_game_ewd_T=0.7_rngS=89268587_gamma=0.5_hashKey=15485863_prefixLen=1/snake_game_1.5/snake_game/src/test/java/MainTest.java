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
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.reset();
        snakeGame.setFoodPosition(4, 2);
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2), eat food
        snakeGame.move(); // Move to (5, 2), hit wall
        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.reset();
        snakeGame.setFoodPosition(4, 2);
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2)
        snakeGame.move(); // Move to (4, 2), eat food
        snakeGame.move(); // Move to (5, 2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (5, 1)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (4, 1)
        snakeGame.move(); // Move to (3, 1)
        snakeGame.move(); // Move to (2, 1)
        snakeGame.move(); // Move to (2, 2), hit self
        assertTrue(snakeGame.isGameOver());
    }
}