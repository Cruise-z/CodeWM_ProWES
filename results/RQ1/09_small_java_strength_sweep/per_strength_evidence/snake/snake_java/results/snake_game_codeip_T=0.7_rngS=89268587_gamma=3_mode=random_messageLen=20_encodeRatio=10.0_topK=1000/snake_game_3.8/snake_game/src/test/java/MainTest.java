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
        // we do not assert anything here, we only care about it running correctly.
        assertTrue(true, "Main.main should run successfully without exceptions.");
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Change direction to LEFT (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);
        // Move the game
        game.move();
        // Get head position, score, game status, and snake length
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected head position should remain at (3,2) on a 5x5 grid
        assertEquals(new Main.Point(3, 2), headPosition, "After moving RIGHT and changing direction to LEFT, head position should remain at (3,2)");
        // Expected score should remain 0 since no food was consumed
        assertEquals(0, score, "Score should remain 0 since no food was consumed");
        // Game over should remain false since no collision occurred
        assertFalse(gameOver, "Game over should remain false since no collision occurred");
        // Snake length should remain 2 since no food was consumed
        assertEquals(2, snakeLength, "Snake length should remain 2 since no food was consumed");
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        // Move the game
        game.move();
        // Get head position, score, snake length, game status
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        int snakeLength = game.getSnakeLength();
        boolean gameOver = game.isGameOver();

        // Expected head position should now be (3,2) on a 5x5 grid
        assertEquals(new Main.Point(3, 2), headPosition, "After moving RIGHT onto food, head position should now be (3,2)");
        // Expected score should now be 1 since food was consumed
        assertEquals(1, score, "Score should now be 1 since food was consumed");
        // Snake length should now be 3 since it grew after eating food
        assertEquals(3, snakeLength, "Snake length should now be 3 since it grew after eating food");
        // Game over should remain false since no collision occurred
        assertFalse(gameOver, "Game over should remain false since no collision occurred");
    }
}