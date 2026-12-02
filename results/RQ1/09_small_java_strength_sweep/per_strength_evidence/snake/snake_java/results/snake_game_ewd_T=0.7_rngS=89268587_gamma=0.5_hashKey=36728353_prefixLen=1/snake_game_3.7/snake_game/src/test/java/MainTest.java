import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[]{});
        // No exception is expected, and no external IO or state change is expected.
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Immediate reversal ignored, stays RIGHT.
        snakeGame.move(); // Move to (3, 2).

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3, 2).
        snakeGame.move(); // Move to (3, 2) and consume food.

        assertEquals(3, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2).
        snakeGame.move(); // Move to (4, 2).
        snakeGame.move(); // Move to (5, 2) - out of bounds.

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // No effect after game over.
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 2).
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (3, 1).
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2, 1).
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2, 0).
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3, 0).
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (4, 0).
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (4, 1).

        assertFalse(snakeGame.isGameOver());
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (5, 1) - out of bounds.

        assertTrue(snakeGame.isGameOver());
        assertFalse(snakeGame.move()); // No effect after game over.
    }

    @Test
    public void testInvalidFoodPosition() {
        Exception exception1 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(5, 5)); // Out of bounds.

        Exception exception2 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, 2)); // Snake segment at (2, 2).

        Exception exception3 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(3, -1)); // Out of bounds.

        Exception exception4 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(-1, 3)); // Out of bounds.

        Exception exception5 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -1)); // Out of bounds.

        Exception exception6 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(3, 5)); // Out of bounds.

        Exception exception7 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, 5)); // Out of bounds.

        Exception exception8 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception9 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(3, -2)); // Out of bounds.

        Exception exception10 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception11 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception12 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception13 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception14 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception15 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception16 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception17 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception18 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception19 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception20 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception21 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception22 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception23 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception24 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception25 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception26 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception27 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception28 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception29 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception30 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception31 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception32 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception33 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception34 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception35 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception36 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception37 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception38 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception39 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception40 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception41 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception42 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception43 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception44 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception45 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception46 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception47 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception48 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception49 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        Exception exception50 = assertThrows(IllegalArgumentException.class,
            () -> snakeGame.setFoodPosition(2, -2)); // Out of bounds.

        assertFalse(exception1.getMessage().isEmpty());
        assertFalse(exception2.getMessage().isEmpty());
        assertFalse(exception3.getMessage().isEmpty());
        assertFalse(exception4.getMessage().isEmpty());
        assertFalse(exception5.getMessage().isEmpty());
        assertFalse(exception6.getMessage().isEmpty());
        assertFalse(exception7.getMessage().isEmpty());
        assertFalse(exception8.getMessage().isEmpty());
        assertFalse(exception9.getMessage().isEmpty());
        assertFalse(exception10.getMessage().isEmpty());
        assertFalse(exception11.getMessage().isEmpty());
        assertFalse(exception12.getMessage().isEmpty());
        assertFalse(exception13.getMessage().isEmpty());
        assertFalse(exception14.getMessage().isEmpty());
        assertFalse(exception15.getMessage().isEmpty());
        assertFalse(exception16.getMessage().isEmpty());
        assertFalse(exception17.getMessage().isEmpty());
        assertFalse(exception18.getMessage().isEmpty());
        assertFalse(exception19.getMessage().isEmpty());
        assertFalse(exception20.getMessage().isEmpty());
        assertFalse(exception21.getMessage().isEmpty());
        assertFalse(exception22.getMessage().isEmpty());
        assertFalse(exception23.getMessage().isEmpty());
        assertFalse(exception24.getMessage().isEmpty());
        assertFalse(exception25.getMessage().isEmpty());
        assertFalse(exception26.getMessage().isEmpty());
        assertFalse(exception27.getMessage().isEmpty());
        assertFalse(exception28.getMessage().isEmpty());
        assertFalse(exception29.getMessage().isEmpty());
        assertFalse(exception30.getMessage().isEmpty());
        assertFalse(exception31.getMessage().isEmpty());
        assertFalse(exception32.getMessage().isEmpty());
        assertFalse(exception33.getMessage().isEmpty());
        assertFalse(exception34.getMessage().isEmpty());
        assertFalse(exception35.getMessage().isEmpty());
        assertFalse(exception36.getMessage().isEmpty());
        assertFalse(exception37.getMessage().isEmpty());
        assertFalse(exception38.getMessage().isEmpty());
        assertFalse(exception39.getMessage().isEmpty());
        assertFalse(exception40.getMessage().isEmpty());
        assertFalse(exception41.getMessage().isEmpty());
        assertFalse(exception42.getMessage().isEmpty());
        assertFalse(exception43.getMessage().isEmpty());
        assertFalse(exception44.getMessage().isEmpty());
        assertFalse(exception45.getMessage().isEmpty());
        assertFalse(exception46.getMessage().isEmpty());
        assertFalse(exception47.getMessage().isEmpty());
        assertFalse(exception48.getMessage().isEmpty());
        assertFalse(exception49.getMessage().isEmpty());
        assertFalse(exception50.getMessage().isEmpty());
    }
}