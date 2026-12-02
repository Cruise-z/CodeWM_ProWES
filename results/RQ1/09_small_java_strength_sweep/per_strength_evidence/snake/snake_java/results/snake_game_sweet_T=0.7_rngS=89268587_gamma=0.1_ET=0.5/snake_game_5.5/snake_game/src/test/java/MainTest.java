import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // Execute the main method, which creates a game, performs moves, and exits naturally
        Main.main(new String[]{});
        // Verify that no exceptions are thrown and no side effects occur by the main method
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head=(2,2)
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction to LEFT
        game.move(); // Move one step in current direction (RIGHT)
        // Verify that head moved to (3,2), score remained 0, game not over, length remains 2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        // Verify food is set correctly
        assertNotNull(game.food);
        assertEquals(new Main.Point(3, 2), game.food);
        // Move one step in current direction (RIGHT)
        game.move();
        // Verify that head moved to (3,2), ate food, score becomes 1, length grows to 3, game not over
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}