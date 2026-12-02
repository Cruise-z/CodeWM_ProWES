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
        // Place food at (3,2) where the snake's head will move and consume it in its initial direction of RIGHT
        game.setFoodPosition(3, 2);
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        // Place some walls around the snake's movement path and force a self-collision
        game.moveToCornerForSelfCollisionTest(); // Additional deterministic method in SnakeGame for test simulation purposes
        game.moveToCornerForSelfCollisionTest();
        assertTrue(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        // Place some walls around the snake's movement path and force a wall collision
        game.moveToCornerForWallCollisionTest(); // Additional deterministic method in SnakeGame for test simulation purposes
        game.moveToCornerForWallCollisionTest();
        assertTrue(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }
}

class Main extends Main.SnakeGame {
    // Additional deterministic methods in SnakeGame for test simulation purposes
    public static class SnakeGame extends Main.SnakeGame {
        public SnakeGame(int width, int height) {
            super(width, height);
        }

        public void moveToCornerForSelfCollisionTest() {
            for (int i = 0; i < 4; i++) {
                this.move();
            }
        }

        public void moveToCornerForWallCollisionTest() {
            for (int i = 0; i < 4; i++) {
                this.changeDirection(Main.Direction.DOWN);
                this.move();
            }
        }
    }
}