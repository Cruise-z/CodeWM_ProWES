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
        // Call the main method to test its execution
        Main.main(new String[]{});
        // Since the main method is deterministic and should have no side effects, we assert that no exceptions are thrown.
        // This test does not verify internal state but ensures the method completes normally.
        assertTrue(true, "Main.main should execute without throwing exceptions");
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, score=0, gameOver=false, length=2, head at (2,2)
        // Requesting LEFT (immediate opposite of RIGHT), which should be ignored.
        game.changeDirection(Main.Direction.LEFT);

        // Move the snake to check the state after the move
        game.move();

        // Expected: getHeadPosition returns new Point(3, 2), score=0, gameOver=false, length=2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction=RIGHT, score=0, gameOver=false, length=2, head at (2,2)
        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Move the snake to consume the food
        game.move();

        // Expected: getHeadPosition returns new Point(3, 2), score=1, length=3, gameOver=false
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}