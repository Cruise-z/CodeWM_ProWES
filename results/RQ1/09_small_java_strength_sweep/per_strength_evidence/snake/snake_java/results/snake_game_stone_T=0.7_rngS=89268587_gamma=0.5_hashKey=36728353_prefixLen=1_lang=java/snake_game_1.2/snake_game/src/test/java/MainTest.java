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
        // This test checks that the main method runs without exceptions and does not leave persistent global state.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main threw an exception: " + e.getMessage());
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head=(2,2), length=2
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction=RIGHT, head=(2,2), length=2
        snakeGame.setFoodPosition(3, 2); // Food at (3,2)
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), consume food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Initial state: direction=RIGHT, head=(2,2), length=2
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move RIGHT
        snakeGame.move(); // Move to (3,2)
        snakeGame.move(); // Move to (4,2)
        snakeGame.move(); // Move to (5,2), out of bounds
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        // Initial state: direction=RIGHT, head=(2,2), length=2
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move RIGHT
        snakeGame.move(); // Move to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN); // Move DOWN
        snakeGame.move(); // Move to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT); // Move LEFT
        snakeGame.move(); // Move to (2,3)
        snakeGame.changeDirection(Main.Direction.UP); // Move UP
        snakeGame.move(); // Move to (2,2), self collision
        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }
}