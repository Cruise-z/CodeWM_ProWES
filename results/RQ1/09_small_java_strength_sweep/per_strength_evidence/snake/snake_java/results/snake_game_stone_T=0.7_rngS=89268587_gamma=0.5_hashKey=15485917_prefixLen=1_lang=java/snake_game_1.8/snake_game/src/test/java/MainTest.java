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
        game.setFoodPosition(4, 2); // Move snake towards the right edge
        game.move(); // Move to (3,2)
        game.move(); // Move to (4,2)
        game.move(); // Move to (5,2) which is out of bounds
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Create a self-collision scenario
        game.setFoodPosition(3, 2); // Move snake towards the right edge
        game.move(); // Move to (3,2)
        game.setFoodPosition(4, 2); // Move snake towards the right edge
        game.move(); // Move to (4,2)
        game.setFoodPosition(4, 3); // Move snake down
        game.move(); // Move to (4,3)
        game.setFoodPosition(3, 3); // Move snake left
        game.move(); // Move to (3,3)
        game.setFoodPosition(2, 3); // Move snake left
        game.move(); // Move to (2,3)
        game.setFoodPosition(1, 3); // Move snake left
        game.move(); // Move to (1,3)
        game.setFoodPosition(1, 2); // Move snake up
        game.move(); // Move to (1,2)
        game.setFoodPosition(1, 1); // Move snake up
        game.move(); // Move to (1,1)
        game.setFoodPosition(2, 1); // Move snake right
        game.move(); // Move to (2,1)
        game.setFoodPosition(3, 1); // Move snake right
        game.move(); // Move to (3,1)
        game.setFoodPosition(3, 2); // Move snake down
        game.move(); // Move to (3,2)
        game.setFoodPosition(4, 2); // Move snake right
        game.move(); // Move to (4,2)
        game.setFoodPosition(4, 3); // Move snake down
        game.move(); // Move to (4,3)
        game.setFoodPosition(3, 3); // Move snake left
        game.move(); // Move to (3,3)
        game.setFoodPosition(3, 4); // Move snake down
        game.move(); // Move to (3,4)
        game.setFoodPosition(2, 4); // Move snake left
        game.move(); // Move to (2,4)
        game.setFoodPosition(1, 4); // Move snake left
        game.move(); // Move to (1,4)
        game.setFoodPosition(1, 3); // Move snake up
        game.move(); // Move to (1,3)
        game.setFoodPosition(1, 2); // Move snake up
        game.move(); // Move to (1,2)
        game.setFoodPosition(1, 1); // Move snake up
        game.move(); // Move to (1,1)
        game.setFoodPosition(2, 1); // Move snake right
        game.move(); // Move to (2,1)
        game.setFoodPosition(3, 1); // Move snake right
        game.move(); // Move to (3,1)
        game.setFoodPosition(3, 2); // Move snake down
        game.move(); // Move to (3,2)
        game.setFoodPosition(3, 3); // Move snake down
        game.move(); // Move to (3,3) - Self collision here
        assertTrue(game.isGameOver());
    }
}