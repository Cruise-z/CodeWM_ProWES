import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply verifies that the entry point runs without errors
        Main.main(new String[]{});
        // Since there are no side effects and no output, we just ensure it completes successfully
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as current direction is RIGHT
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2) after moving RIGHT");
        assertEquals(0, game.getScore(), "Score should be 0 as no food was consumed");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should be 2 as no growth occurred");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Setting food at (3, 2)
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3, 2) after consuming food");
        assertEquals(1, game.getScore(), "Score should be 1 as food was consumed");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should be 3 after growing");
    }
}