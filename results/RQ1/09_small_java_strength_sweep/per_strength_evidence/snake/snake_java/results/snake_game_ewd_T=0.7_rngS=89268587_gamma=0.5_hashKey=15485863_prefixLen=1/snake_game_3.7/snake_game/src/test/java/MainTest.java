// src/test/java/MainTest.java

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
        snakeGame.move(); // Initial move RIGHT from (2,2) to (3,2)

        snakeGame.changeDirection(Main.Direction.LEFT); // Attempting immediate LEFT, should be ignored
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from (2,2) to (3,2), eat food
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength()); // Snake should grow to length 3
    }

    @Test
    public void testWallCollision() {
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.setFoodPosition(4, 2);

        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and game over

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setDirection(Main.Direction.DOWN); // Change direction DOWN from initial RIGHT
        snakeGame.move(); // Move DOWN from (2,2) to (2,3)
        snakeGame.setDirection(Main.Direction.LEFT); // Change direction LEFT
        snakeGame.move(); // Move LEFT from (2,3) to (1,3)
        snakeGame.setDirection(Main.Direction.UP); // Change direction UP
        snakeGame.move(); // Move UP from (1,3) to (1,2)

        snakeGame.setDirection(Main.Direction.RIGHT); // Change direction RIGHT
        snakeGame.move(); // Move RIGHT from (1,2) to (2,2), self collision

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSetFoodInvalidCoordinates() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0), "Food position out of bounds");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0), "Food position out of bounds");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, -1), "Food position out of bounds");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, 5), "Food position out of bounds");
    }

    @Test
    public void testSetFoodOccupiesSnake() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)

        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2), "Food position occupies a snake segment");
    }

    @Test
    public void testReset() {
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testInitialSnakePosition() {
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testInitialSnakeLength() {
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testInitialSnakeScore() {
        assertEquals(0, snakeGame.getScore());
    }

    @Test
    public void testInitialSnakeGameOverState() {
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testInitialSnakeDirection() {
        assertEquals(Main.Direction.RIGHT, snakeGame.getSnakeDirection());
    }

    // Utility to get direction, since there's no public getter, we add one in the SnakeGame for test purposes.
}