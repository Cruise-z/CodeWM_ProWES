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
    public void testWallCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Move the snake towards the wall
        game.setFoodPosition(4, 2); // Move snake towards the right
        game.move();
        game.move();
        game.move();
        game.move();
        game.move(); // This should trigger a wall collision
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Make the snake turn back into itself
        game.setFoodPosition(3, 2); // Move snake towards the right
        game.move();
        game.setFoodPosition(4, 2); // Move snake towards the right again
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.setFoodPosition(4, 1); // Move snake up
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.setFoodPosition(3, 1); // Move snake left
        game.move();
        game.setFoodPosition(2, 1); // Move snake left again
        game.move();
        game.changeDirection(Main.Direction.DOWN);
        game.setFoodPosition(2, 2); // Move snake down
        game.move();
        game.setFoodPosition(2, 3); // Move snake down again
        game.move();
        game.changeDirection(Main.Direction.RIGHT); // Snake should now collide with tail
        game.move();
        assertTrue(game.isGameOver());
    }
}