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
        // This test is a bit trivial as the main method doesn't have assertions or side effects to verify.
        // We're ensuring that it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored as it's opposite to the initial direction (RIGHT)
        snakeGame.move(); // Move RIGHT, head should be at (2, 2)

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, head should be at (4, 2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(1, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 2, length should be 4

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP, score should be 2, length should be 4
        snakeGame.move(); // Move UP, score should be 2, length should be 4

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT, score should be 2, length should be 4

        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN, score should be 2, length should be 4

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT, score should be 2, length should be 4

        snakeGame.move(); // Move LEFT, score should be 2, length should be 4

        assertTrue(snakeGame.isGameOver()); // Game over due to self-collision
        assertEquals(2, snakeGame.getScore());
        assertEquals(4, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, game over due to wall collision

        assertTrue(snakeGame.isGameOver()); // Game over due to wall collision
        assertEquals(1, snakeGame.getScore());
        assertEquals(4, snakeGame.getSnakeLength());
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 1, length should be 3
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertNull(snakeGame.food);
    }

    @Test
    public void testSetFoodPositionWithinBounds() {
        snakeGame.setFoodPosition(1, 1);

        assertEquals(new Main.Point(1, 1), snakeGame.food);
    }

    @Test
    public void testSetFoodPositionOutsideBounds() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0));
        assertEquals("Food position out of bounds", exception.getMessage());
    }

    @Test
    public void testSetFoodPositionOnSnake() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2));
        assertEquals("Food position occupied by snake", exception.getMessage());
    }

    @Test
    public void testSnakeLengthIncreasesAfterFoodConsumption() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 1, length should be 3
        assertEquals(3, snakeGame.getSnakeLength());

        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 2, length should be 4
        assertEquals(4, snakeGame.getSnakeLength());
    }

    @Test
    public void testSnakeMovesCorrectlyAfterChangeOfDirection() {
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP, head should be at (2, 1)
        assertEquals(new Main.Point(2, 1), snakeGame.getHeadPosition());
    }

    @Test
    public void testSnakeDoesNotMoveWhenGameOver() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, consume food, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, game over due to wall collision

        assertTrue(snakeGame.isGameOver()); // Game over due to wall collision

        snakeGame.move(); // Attempt to move again, game over should remain true
        assertTrue(snakeGame.isGameOver()); // Game over should still be true
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
    }
}