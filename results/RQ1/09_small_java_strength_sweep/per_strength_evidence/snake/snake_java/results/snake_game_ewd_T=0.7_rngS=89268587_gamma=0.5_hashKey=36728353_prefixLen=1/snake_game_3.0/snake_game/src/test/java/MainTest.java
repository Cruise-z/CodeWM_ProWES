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
        Main.main(new String[]{});
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, since current direction is RIGHT
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Snake moves right and consumes food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // (3, 2)
        snakeGame.move(); // (4, 2)
        snakeGame.move(); // (5, 2) - wall collision
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // (3, 2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // (3, 3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // (2, 3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Self collision at (2, 2)
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testReset() {
        snakeGame.move(); // (3, 2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // (3, 1)
        snakeGame.setFoodPosition(3, 0);
        snakeGame.move(); // (3, 0) - consume food
        snakeGame.reset();

        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(null, snakeGame.food);
    }
}