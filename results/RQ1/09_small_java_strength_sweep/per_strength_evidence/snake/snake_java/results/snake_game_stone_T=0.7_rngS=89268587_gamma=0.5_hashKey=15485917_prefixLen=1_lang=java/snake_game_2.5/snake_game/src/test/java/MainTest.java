import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply verifies that the entry point runs without errors
        Main.main(new String[]{});
        // Since there are no side effects and no external IO, we just ensure it completes successfully
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored as current direction is RIGHT
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        assertFalse(game.isGameOver());
        game.move(); // Move right into a wall
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        assertFalse(game.isGameOver());
        game.setFoodPosition(1, 2); // Position food to make snake grow towards its body
        game.move();
        game.move();
        assertFalse(game.isGameOver());
        game.move(); // Move into itself
        assertTrue(game.isGameOver());
    }
}