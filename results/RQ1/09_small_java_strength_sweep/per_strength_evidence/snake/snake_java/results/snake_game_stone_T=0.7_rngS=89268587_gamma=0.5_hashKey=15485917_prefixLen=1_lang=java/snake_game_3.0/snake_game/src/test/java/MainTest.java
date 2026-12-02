import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No need for explicit assertions as main() is expected to return normally without side effects
        Main.main(new String[]{});
        // If main() completes successfully, the test passes
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Change direction to LEFT (immediate opposite of initial RIGHT)
        game.changeDirection(Main.Direction.LEFT);
        // Move the snake
        game.move();

        // Assert that the direction was ignored and moved as expected
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Moved right from (2,2) to (3,2)
        assertEquals(2, headPosition.y);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Set food at position (3,2)
        game.setFoodPosition(3, 2);
        // Move the snake towards the food
        game.move();

        // Assert that the snake ate the food and grew in length
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Moved right from (2,2) to (3,2)
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // Snake length increased to 3
    }
}