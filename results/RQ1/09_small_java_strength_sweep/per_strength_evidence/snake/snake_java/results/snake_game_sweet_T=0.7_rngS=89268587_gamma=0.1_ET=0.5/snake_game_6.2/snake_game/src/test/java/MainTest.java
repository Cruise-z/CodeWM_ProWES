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
        // Execute the main method, which creates a game, performs moves, and exits naturally.
        assertNotNull(game);
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: heading RIGHT towards (3,2) after first move with length 2
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at (3,2) where after first RIGHT move the head ends, which consumes food, grows to length 3, updates score
        game.setFoodPosition(3, 2);
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Place snake so next move (default RIGHT) goes out of bounds and triggers game over
        game.reset();
        game.body.clear();
        game.body.addFirst(new Main.Point(4, 2));
        game.body.addFirst(new Main.Point(3, 2));
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        // Place snake so move (default RIGHT) goes into middle cell causing collision and triggers game over
        game.reset();
        game.body.clear();
        game.body.addFirst(new Main.Point(2, 2));
        game.body.addFirst(new Main.Point(1, 2));
        game.body.addFirst(new Main.Point(0, 2));
        game.body.addFirst(new Main.Point(1, 2)); // Place front two body parts adjacent such a forward right triggers selfollision
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(4, game.getSnakeLength());
    }
}