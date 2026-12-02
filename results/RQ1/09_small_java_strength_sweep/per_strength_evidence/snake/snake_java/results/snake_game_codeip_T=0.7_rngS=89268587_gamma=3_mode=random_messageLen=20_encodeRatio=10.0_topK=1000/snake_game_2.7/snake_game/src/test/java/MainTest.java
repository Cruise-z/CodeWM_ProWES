
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test main entrypoint returns normally without throwing, does no external IO, and leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Call the main method
        Main.main(new String[]{});

        // Since the main method is deterministic and does not return anything,
        // we just need to ensure no exceptions are thrown, which is handled by JUnit.
        // Additionally, we verify that no side effects persist by creating a new game instance
        // and checking its initial state.
        Main.SnakeGame gameAfterMain = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, gameAfterMain.direction);
        assertEquals(0, gameAfterMain.score);
        assertFalse(gameAfterMain.isGameOver());
        assertEquals(2, gameAfterMain.getSnakeLength());
        assertNull(gameAfterMain.food);
        assertEquals(new Main.Point(2, 2), gameAfterMain.getHeadPosition());
    }

    // From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5×5 grid, score=0, gameOver=false, length=2.
    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Attempt to change direction to LEFT, which should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move the snake in the current direction
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // With food at (3,2) on a 5×5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.
    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Move the snake in the current direction
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}