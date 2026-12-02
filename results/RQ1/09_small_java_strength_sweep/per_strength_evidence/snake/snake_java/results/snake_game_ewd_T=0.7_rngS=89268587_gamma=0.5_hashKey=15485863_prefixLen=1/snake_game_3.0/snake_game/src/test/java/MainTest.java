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
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempting immediate reversal should be ignored
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2), consume food

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2), already here but no effect now
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        assertTrue(snakeGame.isGameOver());
        assertEquals(1, snakeGame.getScore());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.setDirection(Main.Direction.DOWN); // Change direction DOWN from RIGHT
        snakeGame.move(); // Move DOWN from (3,2) to (3,3)
        snakeGame.setDirection(Main.Direction.LEFT); // Change direction LEFT from DOWN
        snakeGame.move(); // Move LEFT from (3,3) to (2,3)
        snakeGame.setDirection(Main.Direction.UP); // Change direction UP from LEFT
        snakeGame.move(); // Move UP from (2,3) to (2,2), hit itself and end game

        assertTrue(snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());
        assertEquals(4, snakeGame.getSnakeLength()); // Body size increased by 1 before collision is detected
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testSetFoodPositionInvalid() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0)); // Out of bounds
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0)); // Out of bounds
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, -1)); // Out of bounds
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, 5)); // Out of bounds

        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(3, 2)); // Occupied by snake
    }

    @Test
    public void testReset() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), consume food
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testMoveWhenGameOver() {
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        snakeGame.move(); // Attempting move when game over should do nothing
        assertTrue(snakeGame.isGameOver());
        assertEquals(1, snakeGame.getScore());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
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
    public void testInitialSnakeGameOverStatus() {
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testInitialSnakeDirection() {
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
    }
}