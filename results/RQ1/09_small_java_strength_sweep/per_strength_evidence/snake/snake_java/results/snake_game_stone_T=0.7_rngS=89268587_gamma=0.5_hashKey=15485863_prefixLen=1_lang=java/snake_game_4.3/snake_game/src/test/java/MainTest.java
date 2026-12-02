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
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.changeDirection(Main.Direction.LEFT); // Request to change direction to LEFT
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after two RIGHT moves ignoring LEFT request");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 as no food was eaten");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over

        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after consuming food");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 after consuming food");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 after consuming food");
    }

    @Test
    public void testSetFoodPosition() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)
        assertEquals(snakeGame.food.x, 4, "Food should be at x=4 after setting");
        assertEquals(snakeGame.food.y, 2, "Food should be at y=2");

        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 2), "Should throw IllegalArgumentException for negative x");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 2), "Should throw IllegalArgumentException for out of bound x");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(4, -1), "Should throw IllegalArgumentException for negative y");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(4, 5), "Should throw IllegalArgumentException for out of bound y");

        snakeGame.setFoodPosition(2, 2); // Place food at snake's head (2,2)
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2), "Should throw IllegalArgumentException for placing food on the snake");
    }

    @Test
    public void testMoveIntoWall() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over

        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after last valid move");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 after consuming food");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 after consuming food");
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after collision into wall");
    }

    @Test
    public void testMoveIntoSelf() {
        snakeGame.setDirection(Main.Direction.DOWN); // Change direction DOWN
        snakeGame.move(); // Move DOWN from initial (2,2) to (2,3)
        snakeGame.setDirection(Main.Direction.LEFT); // Change direction LEFT
        snakeGame.move(); // Move LEFT from (2,3) to (1,3)
        snakeGame.setDirection(Main.Direction.UP);   // Change direction UP
        snakeGame.move(); // Move UP from (1,3) back to (1,2)
        snakeGame.setDirection(Main.Direction.RIGHT); // Change direction RIGHT
        snakeGame.move(); // Move RIGHT from (1,2) back to (2,2), collision into itself

        assertEquals(snakeGame.getHeadPosition().x, 2, "Head should be at x=2 after last valid move");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 as no food was eaten");
        assertEquals(snakeGame.getSnakeLength(), 4, "Snake length should be 4 after last valid move");
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after collision into itself");
    }
}