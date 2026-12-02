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
        // This test is a bit trivial as the main method doesn't have any return or visible effect outside its execution.
        // We can ensure it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Move RIGHT, head should be at (3, 2)

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Head should be at (4, 2), not moving LEFT

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Eat food, score should be 1, length should be 3, head should be at (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Eat food
        snakeGame.move(); // Eat food
        snakeGame.move(); // Move RIGHT, collide with body
        snakeGame.move(); // Move RIGHT, collide with body again

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Eat food
        snakeGame.move(); // Eat food
        snakeGame.move(); // Move RIGHT, collide with body
        snakeGame.move(); // Move RIGHT, collide with body again
        snakeGame.reset();
        
        snakeGame.move(); // Move RIGHT, head should be at (3, 2)
        snakeGame.move(); // Move RIGHT, head should be at (4, 2)
        snakeGame.move(); // Move RIGHT, collide with wall (x=5 is out of bounds)

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSetFoodPosition() {
        snakeGame.setFoodPosition(3, 2);
        assertEquals(new Main.Point(3, 2), snakeGame.food);

        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 2));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(3, -1));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(3, 5));

        snakeGame.move(); // Move RIGHT, head should be at (3, 2), now food overlaps head
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(3, 2));
    }

    @Test
    public void testReset() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Eat food
        snakeGame.move(); // Eat food
        snakeGame.move(); // Move RIGHT, collide with body
        snakeGame.move(); // Move RIGHT, collide with body again

        assertTrue(snakeGame.isGameOver());

        snakeGame.reset();

        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testValidMoves() {
        snakeGame.move(); // Move RIGHT, head should be at (3, 2)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertFalse(snakeGame.isGameOver());
        
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN, head should be at (3, 3)
        assertEquals(new Main.Point(3, 3), snakeGame.getHeadPosition());
        assertFalse(snakeGame.isGameOver());

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT, head should be at (2, 3)
        assertEquals(new Main.Point(2, 3), snakeGame.getHeadPosition());
        assertFalse(snakeGame.isGameOver());

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP, head should be at (2, 2), back to start
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testInitialSetup() {
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testSnakeLengthIncreaseOnFoodConsumption() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Eat food
        assertEquals(3, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 3);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(4, snakeGame.getSnakeLength());
    }

    @Test
    public void testSnakeLengthDoesNotChangeOnInvalidMove() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Eat food
        assertEquals(3, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 3);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(4, snakeGame.getSnakeLength());

        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT, collide with wall (x=5 is out of bounds)
        assertEquals(4, snakeGame.getSnakeLength());
    }

    @Test
    public void testSnakeLengthDoesNotChangeOnSelfCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Eat food
        assertEquals(3, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 3);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(4, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 4);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(5, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 5);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(6, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 0);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(7, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 1);
        snakeGame.move(); // Move DOWN and eat food
        assertEquals(8, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move DOWN and collide with body
        assertEquals(8, snakeGame.getSnakeLength()); // Length should remain the same
        assertTrue(snakeGame.isGameOver()); // Game should be over
    }
}