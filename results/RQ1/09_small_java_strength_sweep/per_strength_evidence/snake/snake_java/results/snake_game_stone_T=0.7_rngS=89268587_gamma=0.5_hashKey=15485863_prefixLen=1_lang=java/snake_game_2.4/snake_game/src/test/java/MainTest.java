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
        // This test is a bit trivial as the main method doesn't return anything
        // and we are only ensuring it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), consume food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.reset();
        snakeGame.setDirection(Main.Direction.RIGHT);
        for (int i = 0; i < 5; i++) {
            snakeGame.move();
        }
        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.reset();
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2,3)
        snakeGame.setDirection(Main.Direction.UP);
        snakeGame.move(); // Move back to (2,2), collide with body
        assertTrue(snakeGame.isGameOver());
    }
}