
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No exception should be thrown, and the method should return without side effects
        Main.main(new String[]{});
        // Since there's no output or side effect to verify, we simply check for normal execution
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Trying to set direction to opposite of current should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move should be in current direction (RIGHT)
        game.move();
        assertEquals(game.getHeadPosition().x, 3);
        assertEquals(game.getHeadPosition().y, 2);

        // Verify score, game status, and length
        assertEquals(game.getScore(), 0);
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 2);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Move should be in current direction (RIGHT), moving towards food at (3, 2)
        game.move();
        assertEquals(game.getHeadPosition().x, 3);
        assertEquals(game.getHeadPosition().y, 2);

        // Verify score increased and length grew
        assertEquals(game.getScore(), 1);
        assertFalse(game.isGameOver());
        assertEquals(game.getSnakeLength(), 3);
    }

    @Test
    public void testWallCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move right until wall collision
        for (int i = 0; i < 4; i++) {
            game.move();
        }
        assertEquals(game.getHeadPosition().x, 4);
        assertEquals(game.getHeadPosition().y, 2);

        // One more move to hit wall
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(game.getHeadPosition().x, 4); // Head should remain at the last valid position
        assertEquals(game.getHeadPosition().y, 2); // Head should remain at the last valid position
    }

    @Test
    public void testSelfCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(game.getDirection(), Main.Direction.RIGHT);

        // Move right twice, then change direction to DOWN
        for (int i = 0; i < 2; i++) {
            game.move();
        }
        assertEquals(game.getHeadPosition().x, 4);
        assertEquals(game.getHeadPosition().y, 2);

        // Move down twice, then change direction to LEFT
        game.changeDirection(Main.Direction.DOWN);
        for (int i = 0; i < 2; i++) {
            game.move();
        }
        assertEquals(game.getHeadPosition().x, 4);
        assertEquals(game.getHeadPosition().y, 4);

        // Move left, which will cause a self collision
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        assertTrue(game.isGameOver());
        assertEquals(game.getHeadPosition().x, 4); // Head should remain at the last valid position
        assertEquals(game.getHeadPosition().y, 4); // Head should remain at the last valid position
    }
}