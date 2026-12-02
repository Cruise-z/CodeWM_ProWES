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
        // Since the main method is deterministic and does not perform any I/O, we verify no exceptions are thrown.
        // Additional checks can be performed if the main method is extended in the future.
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Initial state of snake: direction=RIGHT, length=2, score=0, gameOver=false, head at (2,2)
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Attempt to change direction to LEFT (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Verify that direction has not changed
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move snake in the direction RIGHT
        game.move();

        // Verify that head position has changed to (3,2), score is 0, game is not over, length is 2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state of snake: direction=RIGHT, length=2, score=0, gameOver=false, head at (2,2)
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Place food at (3,2), which aligns with next move position when moving RIGHT
        game.setFoodPosition(3, 2);

        // Verify that food is placed correctly at (3,2)
        assertEquals(new Main.Point(3, 2), game.food);

        // Move snake in the direction RIGHT (which should consume food at (3,2))
        game.move();

        // Verify that head position has changed to (3,2), score is 1, game is not over, length is 3
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}