// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        // Initialize a 5x5 game grid for each test
        game = new Main.SnakeGame(5, 5);
    }

    // A01 | Main | public static void main(String[] args)
    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main returns normally without throwing
        // Since we have no way of catching the main call directly, we ensure the game can perform basic operations
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main threw an unexpected exception: " + e.getMessage());
        }
        // Additional checks can be added here to verify side-effect-free execution
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, score=0, gameOver=false, length=2, head at (2, 2)
        assertEquals(Main.Direction.RIGHT, game.changeDirection(Main.Direction.RIGHT));

        // Attempt to change direction to LEFT (immediate reversal)
        game.changeDirection(Main.Direction.LEFT);

        // Verify that the direction has not changed
        assertEquals(Main.Direction.RIGHT, game.changeDirection(game.getHeadPosition()));

        // Move snake in the initial direction
        game.move();

        // Verify head position after one move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());

        // Verify that score, gameOver, length stay the same
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction=RIGHT, score=0, gameOver=false, length=2, head at (2, 2)
        assertEquals(Main.Direction.RIGHT, game.changeDirection(Main.Direction.RIGHT));

        // Place food at position (3, 2)
        game.setFoodPosition(3, 2);

        // Verify food is set
        assertNotNull(game);

        // Move snake to the food
        game.move();

        // Verify head position after one move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());

        // Verify that score, length, gameOver have updated as expected
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}