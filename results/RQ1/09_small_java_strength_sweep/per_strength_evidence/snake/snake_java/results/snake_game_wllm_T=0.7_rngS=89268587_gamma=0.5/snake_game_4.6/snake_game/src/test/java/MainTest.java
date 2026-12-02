
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import java.util.Deque;
import java.util.LinkedList;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Call the main method, which should run without exceptions or side effects
        Main.main(new String[] {});
        // No assertions needed as the main method should simply execute without errors
    }

    @Test
    void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Current head position should be (2, 2), direction RIGHT
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(false, game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());

        // Trying to change direction to LEFT which is the reverse of RIGHT, so it should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction); // Direction remains RIGHT

        // Move the snake
        game.move();
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should now be at (3, 2)
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Place food at (3, 2)
        game.setFoodPosition(3, 2);

        // Current head position should be (2, 2), direction RIGHT
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(false, game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(2, game.getSnakeLength());
        assertEquals(foodEquals(game.getFoodPosition(), 3, 2), true, "Food position should be (3, 2)");

        // Move the snake towards the food (RIGHT)
        game.move();
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // Head should now be at (3, 2)
        assertEquals(1, game.getScore()); // Score incremented by 1 as snake ate the food
        assertEquals(3, game.getSnakeLength()); // Length should increase by 1 after eating food
        assertEquals(game.getFoodPosition(), null, "No more food"); // Food should be cleared after consumption
    }

    @Test
    void testWallCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Move the snake to the rightmost boundary
        for (int i = 0; i < 4; i++) {
            game.changeDirection(Main.Direction.RIGHT);
            game.move();
        }
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(4, 2), game.getHeadPosition());

        // Move one more step right which should cause wall collision
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(true, game.isGameOver(), "Wall collision caused game over");
        assertEquals(false, game.getGameOver(), "No state change after gameOver is true");

        // Subsequent moves should have no effect
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(false, game.getGameOver(), "State remains same after gameOver is true");

        // Check that the snake did not move further into wall
        assertEquals(new Main.Point(4, 2), game.getHeadPosition());
    }

    @Test
    void testSelfCollision() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Move the snake to the right twice, then down once
        for (int i = 0; i < 2; i++) {
            game.changeDirection(Main.Direction.RIGHT);
            game.move();
        }
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(4, 2), game.getHeadPosition());

        // Move down once
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        assertEquals(false, game.isGameOver());
        assertEquals(new Main.Point(4, 3), game.getHeadPosition());

        // Move right once causing collision with the body segment
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(true, game.isGameOver(), "Self-collision should cause game over");
        assertEquals(false, game.getGameOver(), "No state change after gameOver is true");

        // Subsequent moves should have no effect
        game.changeDirection(Main.Direction.RIGHT);
        game.move();
        assertEquals(false, game.getGameOver(), "State remains same after gameOver is true");

        // Check that the snake did not move further into itself
        assertEquals(new Main.Point(4, 3), game.getHeadPosition());
    }

    private boolean foodEquals(Main.Point food, int x, int y) {
        return food != null && food.x == x && food.y == y;
    }
}