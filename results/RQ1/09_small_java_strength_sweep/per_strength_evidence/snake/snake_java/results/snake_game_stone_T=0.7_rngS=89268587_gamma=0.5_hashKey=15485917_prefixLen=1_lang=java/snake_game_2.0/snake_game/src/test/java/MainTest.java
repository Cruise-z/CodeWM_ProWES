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
        Main.SnakeGame game = new Main.SnakeGame(3, 3);
        game.setFoodPosition(1, 1);
        game.move(); // Move right to (1, 0)
        game.move(); // Move right to (2, 0)
        game.move(); // Move right to (3, 0) - this is out of bounds
        assertTrue(game.isGameOver());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move(); // Move right to (3, 2)
        game.setFoodPosition(4, 2);
        game.move(); // Move right to (4, 2)
        game.changeDirection(Main.Direction.DOWN);
        game.setFoodPosition(4, 3);
        game.move(); // Move down to (4, 3)
        game.changeDirection(Main.Direction.LEFT);
        game.setFoodPosition(3, 3);
        game.move(); // Move left to (3, 3) - this collides with the body
        assertTrue(game.isGameOver());
        assertEquals(3, game.getScore());
        assertEquals(5, game.getSnakeLength());
    }
}