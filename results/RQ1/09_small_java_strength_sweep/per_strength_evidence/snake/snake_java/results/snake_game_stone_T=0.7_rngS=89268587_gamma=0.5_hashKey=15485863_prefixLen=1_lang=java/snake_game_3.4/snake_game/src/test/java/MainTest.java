import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test is just to ensure that main does not throw exceptions and exits cleanly
        Main.main(new String[]{});
        assertTrue(true, "Main.main should return normally without throwing any exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempting immediate reversal
        snakeGame.move(); // Moving in the original direction RIGHT
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Placing food at (3,2)
        snakeGame.move(); // Moving RIGHT and consuming food
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(3, 2); // Placing food at (3,2)
        snakeGame.move(); // Moving RIGHT and consuming food
        snakeGame.setDirection(Main.Direction.DOWN); // Changing direction DOWN
        snakeGame.move(); // Moving DOWN
        snakeGame.move(); // Moving DOWN and hitting the initial body
        assertTrue(snakeGame.isGameOver(), "Game should be over due to collision with the initial body");
    }

    @Test
    public void testWallCollision() {
        snakeGame.setDirection(Main.Direction.RIGHT); // Changing direction RIGHT
        snakeGame.move(); // Moving to (3,2)
        snakeGame.move(); // Moving to (4,2)
        snakeGame.move(); // Moving to (5,2) which is out of bounds
        assertTrue(snakeGame.isGameOver(), "Game should be over due to wall collision");
    }

    @Test
    public void testSetFoodPositionWithinBounds() {
        snakeGame.setFoodPosition(2, 2); // Valid food position
        assertEquals(new Main.Point(2, 2), snakeGame.food);
    }

    @Test
    public void testSetFoodPositionOutsideBounds() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, -1));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, 5));
    }

    @Test
    public void testSetFoodPositionOnSnake() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2)); // Initial snake body is at (2,2)
    }
}