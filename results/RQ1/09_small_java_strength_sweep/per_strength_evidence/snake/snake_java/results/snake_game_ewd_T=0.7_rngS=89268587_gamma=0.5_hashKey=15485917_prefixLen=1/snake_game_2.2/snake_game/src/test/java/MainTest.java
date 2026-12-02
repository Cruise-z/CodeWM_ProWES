import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply verifies that the main method runs without throwing exceptions
        Main.main(new String[]{});
        // Since there are no assertions here, we assume the method runs successfully if it doesn't throw
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as it's the opposite direction of the current RIGHT
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Head moves right from (2,2) to (3,2)
        assertEquals(2, headPosition.y); // y-coordinate remains the same
        assertEquals(0, game.getScore()); // No food consumed
        assertFalse(game.isGameOver()); // Game continues
        assertEquals(2, game.getSnakeLength()); // Snake length remains the same
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3,2)
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Head moves right from (2,2) to (3,2) where food is located
        assertEquals(2, headPosition.y); // y-coordinate remains the same
        assertEquals(1, game.getScore()); // Score increases by 1
        assertFalse(game.isGameOver()); // Game continues
        assertEquals(3, game.getSnakeLength()); // Snake length increases by 1
    }
}