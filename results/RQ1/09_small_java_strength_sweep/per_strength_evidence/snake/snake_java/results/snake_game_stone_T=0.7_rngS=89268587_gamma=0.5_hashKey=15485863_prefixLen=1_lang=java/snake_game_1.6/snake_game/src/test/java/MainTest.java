import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test is a bit trivial as the main method doesn't return anything and performs no checks.
        // We can only verify that it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored as it's opposite to the initial RIGHT
        snakeGame.move();
        
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Move snake to the edge
        for (int i = 0; i < 2; i++) {
            snakeGame.move(); // Move RIGHT from initial position (2, 2) to (4, 2)
        }
        
        snakeGame.move(); // Attempt to move RIGHT again, causing wall collision

        assertTrue(snakeGame.isGameOver());
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition()); // Head remains at last valid position
        assertEquals(0, snakeGame.getScore());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)

        // Change direction to DOWN and move twice to form a line
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN from (3, 2) to (3, 3)
        snakeGame.move(); // Move DOWN from (3, 3) to (3, 4)

        // Change direction to LEFT and move to create a loop
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT from (3, 4) to (2, 4)

        // Change direction to UP and move to cause self collision
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP from (2, 4) to (2, 3)

        assertTrue(snakeGame.isGameOver());
        assertEquals(new Main.Point(2, 3), snakeGame.getHeadPosition()); // Head remains at last valid position
        assertEquals(0, snakeGame.getScore());
        assertEquals(4, snakeGame.getSnakeLength());
    }
}