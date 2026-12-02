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
        // Since the main method is deterministic and does no external IO, we test it by invoking it
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Fixture setup for the test
        // Initial game state from the SnakeGame constructor: direction=RIGHT, snake body at (2,2), (3,2), score=0, gameOver=false

        // Attempt to change direction to LEFT (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Move the snake one step in the direction
        game.move();

        // Assertions to verify behavior after attempting reversal and moving
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move(), head is at (3,2)");
        assertEquals(0, game.getScore(), "Score did not change after non-food move: score=0");
        assertFalse(game.isGameOver(), "Game is still ongoing, gameOver=false");
        assertEquals(2, game.getSnakeLength(), "Snake length remains 2 after non-food move: length=2");
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture setup for the test
        // Initial game state from the SnakeGame constructor: direction=RIGHT, snake body at (2,2), (3,2), score=0, gameOver=false

        // Place food at position (3,2), which aligns with next move RIGHT
        game.setFoodPosition(3, 2);

        // Move the snake one step in the direction
        game.move();

        // Assertions to verify behavior after consuming food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move(), head is at (3,2), landing on food");
        assertEquals(1, game.getScore(), "Score increased to 1 after consuming food");
        assertEquals(3, game.getSnakeLength(), "Snake grew to length 3 after consuming food");
        assertFalse(game.isGameOver(), "Game is still ongoing, gameOver=false after consuming food");
    }
}