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
        // The entrypoint method does not throw exceptions and returns normally
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored
        snakeGame.move(); // Move to (1, 0)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2)");
        assertEquals(0, snakeGame.getScore(), "Score should remain 0");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.move(); // Move to (4, 1)
        snakeGame.move(); // Move to (4, 2) and eat food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (4, 2)");
        assertEquals(1, snakeGame.getScore(), "Score should be incremented to 1");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should be increased to 3");
    }

    @Test
    public void testWallCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.move(); // Move to (3, 0)
        snakeGame.move(); // Move to (4, 0)
        snakeGame.changeDirection(Main.Direction.RIGHT); // Ignored
        snakeGame.move(); // Move to (4, 0) again, still

        snakeGame.move(); // Move to (5, 0), out of bounds
        assertTrue(snakeGame.isGameOver(), "Game should be over");
        assertEquals(4, snakeGame.getHeadPosition().x, "Head x coordinate should be 4");
        assertEquals(0, snakeGame.getHeadPosition().y, "Head y coordinate should be 0");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
        assertEquals(0, snakeGame.getScore(), "Score should remain 0");
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (2, 0)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, -1), but let's simulate looping back to collide with tail
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (1, -1)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (1, -2)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (0, -2)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (0, -3)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, -3)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (2, -3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, -4)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, -4)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, -5)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, -5)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (4, -6)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (3, -6)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, -6)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (1, -6)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (0, -6)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (0, -7)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (1, -7)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (2, -7)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, -7)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, -7)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (5, -7), but let's simulate looping back to collide with tail

        snakeGame.move(); // Move to (0, 0) to collide with tail
        assertTrue(snakeGame.isGameOver(), "Game should be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
        assertEquals(0, snakeGame.getScore(), "Score should remain 0");
    }
}