
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main returns normally without throwing
        // Since the main method is deterministic and does not perform any I/O, we just call it
        Main.main(new String[]{});
        // No assertion needed, as the method is expected to return normally
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head at (2,2), length=2, score=0, gameOver=false
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to LEFT (immediate opposite of RIGHT), which should be ignored
        game.changeDirection(Main.Direction.LEFT);

        // Verify that direction has not changed
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Perform a move
        game.move();

        // Verify that head has moved right to (3,2), score=0, gameOver=false, length=2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction=RIGHT, head at (2,2), length=2, score=0, gameOver=false
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Place food at position (3,2)
        game.setFoodPosition(3, 2);

        // Perform a move to consume the food
        game.move();

        // Verify that head is at (3,2), score=1, length=3, gameOver=false
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}