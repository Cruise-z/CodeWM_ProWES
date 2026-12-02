import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

## src/test/java/MainTest.java
public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions: " + e.getMessage());
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, since current direction is RIGHT
        snakeGame.move(); // Move to (3, 2)

        assertTrue(snakeGame.getHeadPosition().x == 3 && snakeGame.getHeadPosition().y == 2);
        assertTrue(snakeGame.getScore() == 0);
        assertFalse(snakeGame.isGameOver());
        assertTrue(snakeGame.getSnakeLength() == 2);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (3, 2) and consume the food

        assertTrue(snakeGame.getHeadPosition().x == 3 && snakeGame.getHeadPosition().y == 2);
        assertTrue(snakeGame.getScore() == 1);
        assertTrue(snakeGame.getSnakeLength() == 3);
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollisionEndPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 0)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (5, 0) - wall collision

        assertTrue(snakeGame.isGameOver());
        assertTrue(snakeGame.getSnakeLength() == 3);
    }

    @Test
    public void testSelfCollisionEndPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 0)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, -1)

        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, -1)

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (4, -2)

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (3, -2)

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, -2) - overlap with head at (4, -2)

        assertTrue(snakeGame.isGameOver());
        assertTrue(snakeGame.getSnakeLength() == 5);
    }
}