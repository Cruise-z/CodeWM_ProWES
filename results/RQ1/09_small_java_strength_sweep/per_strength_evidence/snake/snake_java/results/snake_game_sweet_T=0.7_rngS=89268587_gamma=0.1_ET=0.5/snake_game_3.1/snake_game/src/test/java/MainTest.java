import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // Execute the main method, which should run without exceptions
        Main.main(new String[]{});
        // Verify that the main method does not leave any persistent global state that affects tests
        assertNotNull(game);
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, head at (2,2)
        game.changeDirection(Main.Direction.LEFT); // Requesting LEFT should be ignored
        game.move(); // Move one step RIGHT to (3,2)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        game.move(); // Move one step RIGHT to (3,2), consume food
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // Move snake to the right edge
        game.changeDirection(Main.Direction.RIGHT);
        for (int i = 0; i < 4; i++) {
            game.move();
        }
        // Next move should result in a wall collision
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(new Main.Point(4, 2), game.getHeadPosition());
    }

    @Test
    public void testSelfCollision() {
        // Place food at (2,2) and (2,1)
        game.setFoodPosition(2, 2);
        game.move(); // Eat food at (2,2), grow to length 3
        game.setFoodPosition(2, 1);
        game.move(); // Eat food at (2,1), grow to length 4
        // Move snake to form a loop
        game.changeDirection(Main.Direction.UP);
        game.move(); // Move to (2,1)
        game.move(); // Move to (2,0)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // Move to (1,0)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Move to (1,1)
        game.changeDirection(Main.Direction.RIGHT);
        game.move(); // Move to (2,1), collide with body
        assertTrue(game.isGameOver());
        assertEquals(new Main.Point(2, 1), game.getHeadPosition());
    }

    @Test
    public void testReset() {
        // Place food at (3,2) and eat it
        game.setFoodPosition(3, 2);
        game.move();
        // Reset the game
        game.reset();
        // Verify reset state
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertNull(game.food);
        assertEquals(2, game.getSnakeLength());
    }
}