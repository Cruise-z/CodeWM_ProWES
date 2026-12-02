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
        // This test checks that the main method runs without throwing an exception
        Main.main(new String[]{});
        // Since the main method is deterministic and does not alter any global state,
        // we do not assert anything here, other than it runs without exceptions.
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: Initialize a 5x5 game grid
        // Initial state: direction=RIGHT, score=0, gameOver=false, length=2, head at (2,2)

        // Action: Change direction to LEFT (immediate opposite of RIGHT), which should be ignored
        game.changeDirection(Main.Direction.LEFT);

        // Action: Move the snake in the initial direction RIGHT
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
        // Fixture: Initialize a 5x5 game grid
        // Initial state: direction=RIGHT, score=0, gameOver=false, length=2, head at (2,2)

        // Action: Place food at (3,2), which is a valid position within bounds and not occupied by snake body
        game.setFoodPosition(3, 2);

        // Action: Move the snake in the initial direction RIGHT to land on the food at (3,2)
        game.move();

        // Expected: getHeadPosition returns new Point(3, 2), score=1, gameOver=false, length=3
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}