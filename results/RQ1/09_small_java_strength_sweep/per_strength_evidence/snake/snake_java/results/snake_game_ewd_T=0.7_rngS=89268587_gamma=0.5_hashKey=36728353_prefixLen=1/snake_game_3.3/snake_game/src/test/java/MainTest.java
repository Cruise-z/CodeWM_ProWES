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
        // The entry point Main.main should run without errors
        Main.main(new String[]{});
        assertTrue(true, "Main.main should run without errors");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, since current direction is RIGHT
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2) and consume food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2) - OUT OF BOUNDS

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN from (3,2) to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT from (3,3) to (2,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP from (2,3) to (2,2) - SELF COLLISION

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength()); // No growth after game over
    }
}