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
        // No exception should be thrown, and no external IO or System.exit should occur.
        Main.main(new String[]{});
        // Since the main method does not return anything and does not modify any persistent global state,
        // we just verify that it completes successfully.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initially, the snake is facing RIGHT and located at (2,2), (1,2).
        game.changeDirection(Main.Direction.LEFT); // This should be ignored.
        game.move(); // Move one step to the right.
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        game.setFoodPosition(3, 2); // Place food at (3,2).
        game.move(); // Move one step to the right, which lands on the food.
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // Move the snake to the edge of the grid.
        for (int i = 0; i < 4; i++) {
            game.move(); // Move right 4 times.
        }
        game.move(); // Move right again, which should cause a wall collision.
        assertTrue(game.isGameOver());
        assertEquals(new Main.Point(4, 2), game.getHeadPosition()); // Head remains at the last valid position.
    }

    @Test
    public void testSelfCollision() {
        game.changeDirection(Main.Direction.DOWN); // Change direction to down.
        game.move(); // Move down once.
        game.changeDirection(Main.Direction.LEFT); // Change direction to left.
        game.move(); // Move left once.
        game.changeDirection(Main.Direction.UP); // Change direction to up.
        game.move(); // Move up once, causing a self-collision.
        assertTrue(game.isGameOver());
        assertEquals(new Main.Point(2, 1), game.getHeadPosition()); // Head remains at the last valid position.
    }
}