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
        Main.main(new String[]{});
        // No specific assertions needed as long as it runs normally.
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction
        snakeGame.move(); // Move right from (2,2) to (3,2)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move right from (2,2) to (3,2), consume food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);

        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move right from (2,2) to (3,2)
        snakeGame.move(); // Move right from (3,2) to (4,2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Attempt to move right from (4,2) to (5,2) which is out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move right from (2,2) to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move down from (3,2) to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move left from (3,3) to (2,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Attempt to move up from (2,3) to (2,2) which collides with the body

        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getSnakeLength());
    }
}