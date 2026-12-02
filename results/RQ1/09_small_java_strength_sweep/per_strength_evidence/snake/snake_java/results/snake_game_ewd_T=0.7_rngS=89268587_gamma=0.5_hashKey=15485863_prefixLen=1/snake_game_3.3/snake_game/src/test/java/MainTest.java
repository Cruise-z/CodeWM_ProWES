// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test is just to ensure that main does not throw exceptions and exits cleanly
        Main.main(new String[]{});
        assertTrue(true, "Main.main should return normally without throwing any exceptions");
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
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.reset();
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.RIGHT);

        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move(); // Head reaches wall (x=5) here

        assertTrue(snakeGame.isGameOver(), "Snake should be game over after hitting the wall");
    }

    @Test
    public void testSelfCollision() {
        snakeGame.reset();
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.setDirection(Main.Direction.UP);
        snakeGame.setDirection(Main.Direction.UP);

        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move(); // Head collides with body here

        assertTrue(snakeGame.isGameOver(), "Snake should be game over after self collision");
    }

    @Test
    public void testSetFoodPositionWithinBounds() {
        snakeGame.setFoodPosition(2, 2);
        assertEquals(new Main.Point(2, 2), snakeGame.food);
    }

    @Test
    public void testSetFoodPositionOutOfBounds() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(6, 6));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, -1));
    }

    @Test
    public void testSetFoodPositionOnSnake() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move();
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(3, 2)); // Food position is now on the snake
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.setDirection(Main.Direction.UP);
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.setFoodPosition(2, 2);
        snakeGame.move();
        snakeGame.move();
        snakeGame.reset();

        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
        assertEquals(0, snakeGame.score);
        assertFalse(snakeGame.gameOver);
        assertEquals(2, snakeGame.body.size());
        assertEquals(new Main.Point(2, 2), snakeGame.body.peekFirst()); // Head position after reset
        assertEquals(new Main.Point(1, 2), snakeGame.body.peekLast());  // Tail position after reset
        assertEquals(null, snakeGame.food);
    }
}