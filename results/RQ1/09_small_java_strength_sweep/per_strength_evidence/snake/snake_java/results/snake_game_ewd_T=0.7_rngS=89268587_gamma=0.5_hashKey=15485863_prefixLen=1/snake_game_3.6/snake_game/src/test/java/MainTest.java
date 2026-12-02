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
        // This test is just to ensure Main.main() runs without exceptions
        Main.main(new String[]{});
        assertTrue(true, "Main.main() returned normally without throwing");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)

        snakeGame.changeDirection(Main.Direction.LEFT); // Attempt reverse direction, should be ignored
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2), eat food

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength()); // Snake should grow to length 3
    }

    @Test
    public void testWallCollisionEndsGame() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT again from (4,2) to (5,2), hit wall and game over

        assertEquals(new Main.Point(5, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertTrue(snakeGame.isGameOver()); // Game should be over due to wall collision
        assertEquals(3, snakeGame.getSnakeLength()); // Snake should be at length 3
    }

    @Test
    public void testSelfCollisionEndsGame() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT again from (4,2) to (5,2)

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP from (5,2) to (5,1)
        snakeGame.move(); // Move UP from (5,1) to (5,0)

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT from (5,0) to (4,0)
        snakeGame.move(); // Move LEFT again from (4,0) to (3,0)
        snakeGame.move(); // Move LEFT again from (3,0) to (2,0)

        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN from (2,0) to (2,1)
        snakeGame.move(); // Move DOWN again from (2,1) to (2,2), hit itself and game over

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getScore());
        assertTrue(snakeGame.isGameOver()); // Game should be over due to self collision
        assertEquals(5, snakeGame.getSnakeLength()); // Snake should be at length 5 before collision
    }

    @Test
    public void testSetFoodOutsideBounds() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            snakeGame.setFoodPosition(5, 0); // Place food out of bounds
        });

        assertEquals("Food position out of bounds", exception.getMessage());
    }

    @Test
    public void testSetFoodOnSnake() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            snakeGame.setFoodPosition(2, 2); // Place food on the initial snake segment
        });

        assertEquals("Food position cannot overlap with snake", exception.getMessage());
    }

    @Test
    public void testMoveAfterGameOver() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT again from (4,2) to (5,2), hit wall and game over

        snakeGame.move(); // Move RIGHT again from (5,2), but it's game over so no state changes

        assertEquals(new Main.Point(5, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertTrue(snakeGame.isGameOver()); // Game should be over due to wall collision
        assertEquals(3, snakeGame.getSnakeLength()); // Snake should be at length 3
    }

    @Test
    public void testResetRestoresInitialConditions() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2), eat food
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver()); // Game should not be over after reset
        assertEquals(2, snakeGame.getSnakeLength()); // Snake should be restored to initial length 2
        assertEquals(null, snakeGame.food); // Food position should be cleared
    }

    @Test
    public void testInitialSetup() {
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver()); // Game should not be over initially
        assertEquals(2, snakeGame.getSnakeLength()); // Initial snake length should be 2
        assertEquals(null, snakeGame.food); // Initial food position should be null
        assertEquals(Main.Direction.RIGHT, snakeGame.direction); // Initial direction should be right
    }

    @Test
    public void testMoveWithImmediateTurns() {
        snakeGame.move(); // Initial position is (2,2), move RIGHT to (3,2)

        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move from (3,2) UP to (3,1)
        snakeGame.move(); // Move from (3,1) UP to (3,0)

        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move from (3,0) LEFT to (2,0)
        snakeGame.move(); // Move from (2,0) LEFT to (1,0)

        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move from (1,0) DOWN to (1,1)
        snakeGame.move(); // Move from (1,1) DOWN to (1,2)

        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move from (1,2) RIGHT to (2,2), hit itself and game over

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertTrue(snakeGame.isGameOver()); // Game should be over due to self collision
        assertEquals(6, snakeGame.getSnakeLength()); // Snake should be at length 6 before collision
    }
}