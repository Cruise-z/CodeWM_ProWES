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
        snakeGame.changeDirection(Main.Direction.LEFT); // Request immediate LEFT, ignored
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2)

        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after two RIGHT moves ignoring LEFT request");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 as no food was eaten");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall, game over

        assertEquals(snakeGame.getHeadPosition().x, 5, "Head should be at x=5 after two RIGHT moves, hitting the wall");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 as food was eaten");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 after consuming food");
    }

    @Test
    public void testSetFoodPosition() {
        snakeGame.setFoodPosition(4, 2); // Valid position
        assertEquals(snakeGame.getHeadPosition().x, 2, "Head should be at x=2");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2");

        Exception illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> {
            snakeGame.setFoodPosition(-1, 0); // Out of bound
        });
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");

        illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> {
            snakeGame.setFoodPosition(5, 0); // Out of bound
        });
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");

        illegalArgumentException = assertThrows(IllegalArgumentException.class, () -> {
            snakeGame.setFoodPosition(2, 0); // Occupied by snake
        });
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");
    }
}