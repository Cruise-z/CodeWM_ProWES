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
        snakeGame.move();

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollisionEndsGame() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3, game over should be true

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollisionEndsGame() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.setFoodPosition(2, 2);
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP, score should be 2, length should be 4
        snakeGame.setFoodPosition(2, 1);
        snakeGame.move(); // Move UP, score should be 3, length should be 5
        snakeGame.setFoodPosition(2, 0);
        snakeGame.move(); // Move UP, score should be 4, length should be 6
        snakeGame.setFoodPosition(2, 0);
        snakeGame.move(); // Move UP, score should be 4, length should be 6, game over should be true

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testResetRestoresInitialState() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT, score should be 1, length should be 3
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSetFoodPositionWithinBounds() {
        snakeGame.setFoodPosition(1, 1);
        assertEquals(new Main.Point(1, 1), snakeGame.food);

        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, -1));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 5));

        snakeGame.setFoodPosition(2, 2);
        snakeGame.setFoodPosition(2, 2); // Overwrite should work fine

        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2));
    }

    @Test
    public void testMoveWithNoFood() {
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testInitialSetup() {
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }
}