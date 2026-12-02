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
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), eat food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), eat food
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over
        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(2, 1);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), eat food
        snakeGame.setFoodPosition(2, 0);
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.setFoodPosition(2, 0);
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), eat food
        snakeGame.setFoodPosition(2, 0);
        snakeGame.move(); // Move RIGHT from (5,2) to (0,2), eat food
        snakeGame.move(); // Move RIGHT from (0,2) to (1,2), eat food
        snakeGame.move(); // Move RIGHT from (1,2) to (2,2), self collision, game over
        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), eat food
        snakeGame.reset();
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertNull(snakeGame.food);
    }
}