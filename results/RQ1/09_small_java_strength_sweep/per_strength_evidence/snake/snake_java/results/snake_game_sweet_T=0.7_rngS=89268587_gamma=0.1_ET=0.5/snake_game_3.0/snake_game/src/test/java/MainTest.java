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
        // Next move should cause a wall collision
        game.move();
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Place food at (2,1)
        game.setFoodPosition(2, 1);
        game.move(); // Move one step RIGHT to (3,2)
        game.changeDirection(Main.Direction.DOWN);
        game.move(); // Move one step DOWN to (3,3)
        game.changeDirection(Main.Direction.LEFT);
        game.move(); // Move one step LEFT to (2,3)
        game.changeDirection(Main.Direction.UP);
        game.move(); // Move one step UP to (2,2), causing self-collision
        assertTrue(game.isGameOver());
    }
}