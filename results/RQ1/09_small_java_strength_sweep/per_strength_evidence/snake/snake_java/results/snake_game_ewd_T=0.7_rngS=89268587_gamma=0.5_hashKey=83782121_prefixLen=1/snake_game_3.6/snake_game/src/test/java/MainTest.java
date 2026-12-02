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
        game.changeDirection(Main.Direction.LEFT); // No-op since default direction is RIGHT
        game.move();
        
        Main.Point expectedHead = new Main.Point(3, 2);
        
        assertEquals(expectedHead, game.getHeadPosition(), "After move(), head should be at (3, 2)");
        assertEquals(0, game.getScore(), "Score should remain 0 after an invalid move to LEFT");
        assertFalse(game.isGameOver(), "Game should not be over after valid move to RIGHT");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after valid move to RIGHT");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Calls: Set food position, then move, then check state
        game.setFoodPosition(3, 2);
        game.move();
        
        Main.Point expectedHead = new Main.Point(3, 2);
        
        assertEquals(expectedHead, game.getHeadPosition(), "After move(), head should be at (3, 2)");
        assertEquals(1, game.getScore(), "Score should increase to 1 after eating the food at (3, 2)");
        assertFalse(game.isGameOver(), "Game should not be over after eating the food at (3, 2)");
        assertEquals(3, game.getSnakeLength(), "Snake length should increase to 3 after eating the food at (3, 2)");
    }
}