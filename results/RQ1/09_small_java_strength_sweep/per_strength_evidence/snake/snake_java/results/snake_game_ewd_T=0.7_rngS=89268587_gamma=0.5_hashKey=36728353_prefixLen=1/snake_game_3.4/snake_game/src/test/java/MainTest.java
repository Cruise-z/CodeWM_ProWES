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
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            throw new AssertionError("Main.main should run without throwing an exception", e);
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored because it's opposite to initial RIGHT direction
        snakeGame.move(); // Move right from default (2,2) to (3,2)

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Move right from default (2,2) to (3,2) and consume food

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move to (3,2)
        snakeGame.move();
        snakeGame.move(); // Move to (4,2)
        snakeGame.move(); // Move to (5,2) which is out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT); // Move to (3,2)
        snakeGame.move(); // Move to (4,2)
        snakeGame.changeDirection(Main.Direction.DOWN); // Change direction to down
        snakeGame.move(); // Move to (4,3)
        snakeGame.changeDirection(Main.Direction.LEFT); // Change direction to left
        snakeGame.move(); // Move to (3,3)
        snakeGame.changeDirection(Main.Direction.UP); // Change direction to up
        snakeGame.move(); // Move to (3,2) and collide with the body

        assertTrue(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
    }

    @Test
    public void testReset() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move to (4,2) and consume food

        snakeGame.reset();

        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertNull(snakeGame.food);
    }
}