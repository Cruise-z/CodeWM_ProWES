// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The main method returns normally without throwing, does no external IO, and leaves no persistent global state.
        Main.main(new String[]{});
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 after main method");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempting immediate opposite direction
        snakeGame.move();
        assertEquals(snakeGame.getHeadPosition().x, 3, "Head should be at x=3 after one valid move");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after one valid move");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 after one valid move");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after two valid moves with food consumption");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after two valid moves with food consumption");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 after consuming food");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 after consuming food");
    }

    @Test
    public void testCollisionDetectionWall() {
        snakeGame.move(); // Move RIGHT from (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over
        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after collision with wall");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after collision with wall");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 after collision with wall");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after collision with wall");
    }

    @Test
    public void testCollisionDetectionSelf() {
        snakeGame.setDirection(Main.Direction.DOWN); // Change direction to DOWN
        snakeGame.move(); // Move DOWN from (2,2) to (2,3)
        snakeGame.setDirection(Main.Direction.LEFT); // Change direction to LEFT
        snakeGame.move(); // Move LEFT from (2,3) to (1,3)
        snakeGame.setDirection(Main.Direction.UP);   // Change direction to UP
        snakeGame.move(); // Move UP from (1,3) to (1,2)
        snakeGame.setDirection(Main.Direction.RIGHT);// Change direction to RIGHT
        snakeGame.move(); // Move RIGHT from (1,2) to (2,2), self collision, game over
        assertEquals(snakeGame.getHeadPosition().x, 2, "Head should be at x=2 after self collision");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after self collision");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 after self collision");
        assertEquals(snakeGame.getSnakeLength(), 4, "Snake length should be 4 after self collision"); // Last move didn't reduce snake size
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after self collision");
    }

    @Test
    public void testSetFoodPositionWithinBounds() {
        snakeGame.setFoodPosition(1, 1);
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }

    @Test
    public void testSetFoodPositionOutOfBounds() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, -1));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, 5));
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }

    @Test
    public void testSetFoodPositionOnSnake() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(1, 2));
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }
}