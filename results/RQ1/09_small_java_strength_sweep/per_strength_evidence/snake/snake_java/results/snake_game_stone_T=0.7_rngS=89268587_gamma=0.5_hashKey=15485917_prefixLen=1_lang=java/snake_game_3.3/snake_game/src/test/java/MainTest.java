import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This is a simple test to ensure the entry point runs without exceptions
        Main.main(new String[]{});
        // No external IO, System.exit, or side effects expected
        assertTrue(true, "Main.main should execute normally without throwing exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Changing direction to LEFT should be ignored as it is immediate reversal
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "Expected head position x-coordinate to be 3 after move");
        assertEquals(2, headPosition.y, "Expected head position y-coordinate to be 2 after move");

        assertEquals(0, game.getScore(), "Expected score to be 0 as no food was consumed");
        assertFalse(game.isGameOver(), "Expected game not to be over");
        assertEquals(2, game.getSnakeLength(), "Expected snake length to be 2 after move");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Setting food at a specific location
        game.setFoodPosition(3, 2);
        
        // Moving the snake towards the food
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x, "Expected head position x-coordinate to be 3 after move");
        assertEquals(2, headPosition.y, "Expected head position y-coordinate to be 2 after move");

        assertEquals(1, game.getScore(), "Expected score to be 1 as food was consumed");
        assertFalse(game.isGameOver(), "Expected game not to be over");
        assertEquals(3, game.getSnakeLength(), "Expected snake length to be 3 after consuming food");
    }
}