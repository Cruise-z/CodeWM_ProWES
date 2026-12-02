// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The main method returns normally without throwing, does no external IO, and leaves no persistent global state.
        // Since we are testing only this aspect, we just invoke Main.main and expect it to complete normally.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Move RIGHT to (2,3)
        snakeGame.move(); // Move RIGHT to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT); // Change direction to LEFT, but it's ignored
        snakeGame.move(); // Move RIGHT again to (4,3)

        assertEquals(new Main.Point(4, 3), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT to (2,3)
        snakeGame.move(); // Move RIGHT to (3,3)
        snakeGame.move(); // Move RIGHT, consume food (4,3)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testOutOfBoundsGameOver() {
        snakeGame.move(); // Move RIGHT to (2,3)
        snakeGame.move(); // Move RIGHT to (3,3)
        snakeGame.move(); // Move RIGHT to (4,3)
        snakeGame.move(); // Move RIGHT, hit wall (out-of-bound) at (5,3)

        assertEquals(new Main.Point(4, 3), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertEquals(true, snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollisionGameOver() {
        snakeGame.setFoodPosition(1, 2);
        snakeGame.move(); // Move RIGHT to (2,3)
        snakeGame.move(); // Move RIGHT to (3,3)
        snakeGame.move(); // Move RIGHT, consume food (4,3)
        snakeGame.move(); // Move RIGHT, now snake is [(4,3), (3,3), (2,3)]
        snakeGame.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        snakeGame.move(); // Move DOWN to (4,4)
        snakeGame.move(); // Move DOWN to (4,5)
        snakeGame.move(); // Move DOWN to (4,5) again, collide with body [(4,3)]

        assertEquals(new Main.Point(4, 4), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(true, snakeGame.isGameOver());
    }

    @Test
    public void testSetFoodPositionWithinBounds() {
        snakeGame.setFoodPosition(1, 1); // Valid position
        assertEquals(new Main.Point(1, 1), snakeGame.food);
    }

    @Test
    public void testSetFoodPositionOutOfBounds() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0)); // Out of bound
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0)); // Out of bound
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, 5)); // Out of bound
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, -1)); // Out of bound
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2)); // Occupied by snake body
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(1, 2)); // Occupied by snake body
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(1, 3)); // Occupied by snake body
    }
}