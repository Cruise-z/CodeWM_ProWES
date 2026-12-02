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
        game.changeDirection(Main.Direction.LEFT);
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
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(4, 2); // Place food at right edge
        game.changeDirection(Main.Direction.RIGHT);
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        assertFalse(game.isGameOver());
        game.move(); // Move into wall
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food to grow the snake
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        assertFalse(game.isGameOver());
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        assertTrue(game.isGameOver());
    }
}