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
        // This test is a bit trivial as the main method doesn't have any return value or side effects to assert.
        // We can ensure it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // This should be ignored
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
        snakeGame.move(); // Move RIGHT to (2,2)
        snakeGame.move(); // Move RIGHT to (3,2)
        snakeGame.move(); // Move RIGHT to (4,2)
        snakeGame.move(); // Move RIGHT to (5,2), which is out of bounds

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.reset();
        snakeGame.setFoodPosition(2, 1);
        snakeGame.move(); // Move RIGHT to (2,2)
        snakeGame.setFoodPosition(2, 0);
        snakeGame.move(); // Move RIGHT to (2,3)
        snakeGame.setFoodPosition(1, 0);
        snakeGame.move(); // Move RIGHT to (2,0)
        snakeGame.move(); // Move RIGHT to (2,1), which is a self collision

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT to (2,2)

        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertNull(snakeGame.food);
    }
}