
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
        
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(2, game.getSnakeLength(), "Initial length should be 2");

        // Calls: 
        // A07 changeDirection(Main.Direction.LEFT);
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(2, game.getSnakeLength(), "Changing to opposite direction should have no effect on length");

        // A08 move();
        game.move();

        // A04 getHeadPosition();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "After move RIGHT head should be at (3, 2)");
        assertEquals(2, headPosition.y, "After move RIGHT head should be at (3, 2)");

        // A05 getScore();
        assertEquals(0, game.getScore(), "Score should remain 0 after valid move without eating food");

        // A06 isGameOver();
        assertFalse(game.isGameOver(), "Game should not be over");

        // A14 getSnakeLength();
        assertEquals(2, game.getSnakeLength(), "Length should remain 2 after valid move");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(2, game.getSnakeLength(), "Initial length should be 2");

        // Calls: 
        // A09 setFoodPosition(3, 2);
        game.setFoodPosition(3, 2);
        assertEquals(2, game.getSnakeLength(), "Setting food should have no effect on length");

        // A08 move();
        game.move();

        // A04 getHeadPosition();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "After move RIGHT head should be at (3, 2)");
        assertEquals(2, headPosition.y, "After move RIGHT head should be at (3, 2)");

        // A05 getScore();
        assertEquals(1, game.getScore(), "Score should increase by 1 after eating food");

        // A14 getSnakeLength();
        assertEquals(3, game.getSnakeLength(), "Length should increase by 1 after eating food");

        // A06 isGameOver();
        assertFalse(game.isGameOver(), "Game should not be over");
    }
}