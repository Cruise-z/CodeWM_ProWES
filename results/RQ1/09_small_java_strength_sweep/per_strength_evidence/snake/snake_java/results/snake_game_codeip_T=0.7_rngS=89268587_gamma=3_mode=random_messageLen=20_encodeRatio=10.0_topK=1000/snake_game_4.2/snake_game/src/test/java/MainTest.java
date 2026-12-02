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
        Main.main(new String[]{});
        // This test does not have a specific assertion other than normal completion
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()

    // Test that changing direction to the reverse is ignored and moving proceeds as expected
    @Test
    public void testDirectionReversalIgnored() {
        // Initial settings from the SnakeGame constructor
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Attempt to change direction to the reverse (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Verify that changing to the reverse direction was ignored and the direction remained RIGHT
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Perform one move to advance the game
        game.move();

        // Verify that after one RIGHT move, the new head position is as expected
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());          // Verify score remains 0, as food was not consumed
        assertEquals(false, game.isGameOver());      // Verify that game is still ongoing
        assertEquals(2, game.getSnakeLength());      // Verify that length remains 2, as food was not consumed
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A14 | Main.SnakeGame | public int getSnakeLength()

    // Test that when the snake lands on food, its score is incremented, length is increased, food is removed, game is ongoing
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial settings from the SnakeGame constructor
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Place food at (3, 2), which aligns with the path the snake will take moving RIGHT from the initial (2, 2)
        game.setFoodPosition(3, 2);

        // Verify that food was set successfully at the intended location
        assertEquals(new Main.Point(3, 2), game.food);

        // Perform one RIGHT move to land on the food
        game.move();

        // Verify that after one RIGHT move onto food, the new head position is as expected and food was consumed
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());          // Verify that score is incremented to 1
        assertEquals(false, game.isGameOver());      // Verify that game is still ongoing
        assertEquals(3, game.getSnakeLength());      // Verify that length is incremented to 3
    }
}