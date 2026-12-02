import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // No exception should be thrown and no external IO or System.exit should occur
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions", e);
        }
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
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), eat food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over

        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN from (2,2) to (2,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT from (2,3) to (1,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP from (1,3) to (1,2)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (1,2) to (2,2), self collision, game over

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertEquals(4, snakeGame.getSnakeLength());
    }
}