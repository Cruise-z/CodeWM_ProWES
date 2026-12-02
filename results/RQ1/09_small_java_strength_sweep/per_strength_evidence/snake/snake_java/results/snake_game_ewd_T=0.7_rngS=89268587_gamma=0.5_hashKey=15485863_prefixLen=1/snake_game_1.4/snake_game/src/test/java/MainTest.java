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
        Main.main(new String[]{});
        assertTrue(true); // This line ensures the method runs without throwing any exceptions.
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempt to change direction to LEFT (immediate opposite of RIGHT)
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT onto food, consume food, score ++, length ++

        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Move RIGHT until hitting the wall
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.move(); // Move RIGHT from (3, 2) to (4, 2)
        snakeGame.move(); // Move RIGHT from (4, 2) to (5, 2) which is out of bounds

        assertTrue(snakeGame.isGameOver());
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT from initial position (2, 2) to (3, 2)
        snakeGame.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        snakeGame.move(); // Move DOWN from (3, 2) to (3, 3)
        snakeGame.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        snakeGame.move(); // Move LEFT from (3, 3) to (2, 3)
        snakeGame.changeDirection(Main.Direction.UP); // Change direction to UP
        snakeGame.move(); // Move UP from (2, 3) to (2, 2) which is a self-collision

        assertTrue(snakeGame.isGameOver());
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
    }

    @Test
    public void testReset() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT onto food, consume food, score ++, length ++
        snakeGame.reset();

        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertNull(snakeGame.food);
    }
}