import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main entry point runs without errors
        Main.main(new String[]{});
        // Since main() returns normally without side effects, we just verify that no exceptions are thrown
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // Attempt to reverse direction
        game.move(); // Move in current direction (RIGHT)
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(0, game.getScore()); // Score should remain 0
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(2, game.getSnakeLength()); // Snake length should remain 2
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3, 2)
        game.move(); // Move RIGHT into food
        
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should be at (3, 2)
        assertEquals(1, game.getScore()); // Score should be incremented to 1
        assertFalse(game.isGameOver()); // Game should not be over
        assertEquals(3, game.getSnakeLength()); // Snake length should increase to 3
    }
}