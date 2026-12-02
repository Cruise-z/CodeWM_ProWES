import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the entry point runs without errors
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
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT);
        game.setFoodPosition(0, 2); // Move the snake towards the wall
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        game.move(); // This should cause a collision with the wall
        assertTrue(game.isGameOver());
        assertEquals(1, game.getScore()); // No food was consumed after the first move
        assertEquals(2, game.getSnakeLength()); // Snake length should not increase after the collision
    }

    @Test
    public void testSelfCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(1, 2); // Move the snake towards its body
        for (int i = 0; i < 3; i++) {
            game.move();
        }
        game.setFoodPosition(2, 3); // Move the snake down
        game.move();
        game.setFoodPosition(1, 3); // Move the snake left into itself
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(1, game.getScore()); // Only the first piece of food was consumed
        assertEquals(2, game.getSnakeLength()); // Snake length should revert to initial size after collision
    }
}