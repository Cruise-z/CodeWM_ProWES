import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main entry point runs without errors
        Main.main(new String[]{});
        // Since main() returns normally without side effects, we just verify that no exceptions are thrown
        assertTrue(true, "Main.main should return normally without throwing exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Initially, the direction is RIGHT, changing to LEFT should be ignored
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "Head should move right to (3, 2) on a 5x5 grid");
        assertEquals(2, headPosition.y, "Head should move right to (3, 2) on a 5x5 grid");
        
        assertEquals(0, game.getScore(), "Score should remain 0 as no food was consumed");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 as no food was consumed");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);
        
        // Move the snake to consume the food
        game.move();
        
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "Head should land on food at (3, 2) on a 5x5 grid");
        assertEquals(2, headPosition.y, "Head should land on food at (3, 2) on a 5x5 grid");
        
        assertEquals(1, game.getScore(), "Score should increase to 1 as food was consumed");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should increase to 3 as food was consumed");
    }
}