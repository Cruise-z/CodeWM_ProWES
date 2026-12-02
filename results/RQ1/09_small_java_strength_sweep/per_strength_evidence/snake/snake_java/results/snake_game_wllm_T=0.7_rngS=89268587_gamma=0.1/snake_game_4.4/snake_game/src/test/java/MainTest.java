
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
        // Execute the main method, which creates a game, performs moves, and verifies the game state
        Main.main(new String[]{});
        // Since main does not return anything and performs no IO, this assertion just ensures no exceptions are thrown
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify that requesting the opposite direction is ignored
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        game.move(); // Move one step in the current direction (RIGHT)
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at a specific position
        game.setFoodPosition(3, 2);

        // Move one step to eat the food
        game.move();

        // Verify that food is consumed, score is increased, and snake length grows
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        // Place food at the same position the snake's tail will move to
        game.setFoodPosition(2, 2);

        // Make the snake eat the food (tail should remain, head grows to position (2, 2))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(1, 2);

        // Make the snake eat the food (tail should remain, head grows to position (1, 2))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(0, 2);

        // Make the snake eat the food (tail should remain, head grows to position (0, 2))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(0, 1);

        // Make the snake eat the food (tail should remain, head grows to position (0, 1))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(0, 0);

        // Make the snake eat the food (tail should remain, head grows to position (0, 0))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(1, 0);

        // Make the snake eat the food (tail should remain, head grows to position (1, 0))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(2, 0);

        // Make the snake eat the food (tail should remain, head grows to position (2, 0))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(3, 0);

        // Make the snake eat the food (tail should remain, head grows to position (3, 0))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(4, 0);

        // Make the snake eat the food (tail should remain, head grows to position (4, 0))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(4, 1);

        // Make the snake eat the food (tail should remain, head grows to position (4, 1))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(4, 2);

        // Make the snake eat the food (tail should remain, head grows to position (4, 2))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(3, 2);

        // Make the snake eat the food (tail should remain, head grows to position (3, 2))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(3, 3);

        // Make the snake eat the food (tail should remain, head grows to position (3, 3))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(2, 3);

        // Make the snake eat the food (tail should remain, head grows to position (2, 3))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(1, 3);

        // Make the snake eat the food (tail should remain, head grows to position (1, 3))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(0, 3);

        // Make the snake eat the food (tail should remain, head grows to position (0, 3))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(0, 4);

        // Make the snake eat the food (tail should remain, head grows to position (0, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(1, 4);

        // Make the snake eat the food (tail should remain, head grows to position (1, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(2, 4);

        // Make the snake eat the food (tail should remain, head grows to position (2, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(3, 4);

        // Make the snake eat the food (tail should remain, head grows to position (3, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(4, 4);

        // Make the snake eat the food (tail should remain, head grows to position (4, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(4, 4);

        // Change direction to LEFT
        game.changeDirection(Main.Direction.LEFT);

        // Move one step (from position (4, 4) to position (3, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(3, 4);

        // Move one step (from position (3, 4) to position (2, 4)) and collide with body segment at (2, 4)
        game.move();

        // Verify that the game is over after self-collision
        assertTrue(game.isGameOver());
    }

    @Test
    public void testWallCollision() {
        // Place food at the edge of the grid
        game.setFoodPosition(4, 4);

        // Move one step to eat the food (tail should remain, head grows to position (4, 4))
        game.move();

        // Place food at the next position the head will move to
        game.setFoodPosition(4, 4);

        // Change direction to RIGHT (towards the wall)
        game.changeDirection(Main.Direction.RIGHT);

        // Move one step and collide with the wall
        game.move();

        // Verify that the game is over after wall collision
        assertTrue(game.isGameOver());
    }
}