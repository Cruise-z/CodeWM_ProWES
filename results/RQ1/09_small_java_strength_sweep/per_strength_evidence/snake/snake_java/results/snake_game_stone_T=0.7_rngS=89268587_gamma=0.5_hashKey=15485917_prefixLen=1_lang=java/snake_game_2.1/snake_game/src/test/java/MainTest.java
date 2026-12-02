import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the main method runs without throwing exceptions.
        Main.main(new String[]{});
        // Since there are no side effects or external IO, we just ensure it completes successfully.
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Initially, the direction is RIGHT, so changing it to LEFT should be ignored.
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Moved right from initial (2,2)
        assertEquals(2, headPosition.y);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Place food at (3,2) which is to the right of the initial head position (2,2)
        game.setFoodPosition(3, 2);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x); // Moved right onto the food position
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore()); // Score increases by 1
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength()); // Snake length increases by 1
    }
}