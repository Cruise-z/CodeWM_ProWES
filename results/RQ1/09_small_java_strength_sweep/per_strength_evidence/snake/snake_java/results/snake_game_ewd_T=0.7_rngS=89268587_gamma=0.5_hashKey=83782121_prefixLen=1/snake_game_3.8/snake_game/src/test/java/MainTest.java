import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM
        String[] args = {};
        
        // Calls: Main.main with args = empty string array
        Main.main(args);

        // Expected: No exception thrown; method returns; no external IO or System.exit; no persistent global state modified
        assertTrue(true, "Main.main returns normally without side effects");  
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Calls: Change direction to LEFT (should be ignored), then move, then check state
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        game.move();
        Main.Point headPositionAfterMove = game.getHeadPosition();

        // Expected: headPositionAfterMove = (3, 2)
        assertEquals(3, headPositionAfterMove.x);
        assertEquals(2, headPositionAfterMove.y);
        
        // Additional checks:
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);
        
        // Calls: Move right once, then check state
        game.move();
        Main.Point headPositionAfterMove = game.getHeadPosition();

        // Expected: headPositionAfterMove = (3, 2)
        assertEquals(3, headPositionAfterMove.x);
        assertEquals(2, headPositionAfterMove.y);
        
        // Additional checks:
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

}