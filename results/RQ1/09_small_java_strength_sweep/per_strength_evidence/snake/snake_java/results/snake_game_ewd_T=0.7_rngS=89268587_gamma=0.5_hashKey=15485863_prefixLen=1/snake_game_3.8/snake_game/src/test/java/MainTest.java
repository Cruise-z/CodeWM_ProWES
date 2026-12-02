// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class MainTest {
    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5); // Initialize a game with a 5x5 grid
        snakeGame.reset(); // Reset the game to the initial state
    }

    @Test
    public void testMainEntrypoint() {
        // Since the main method doesn't have any side effects that we can easily test in this unit test setup,
        // we just invoke it. It should return normally without throwing any exceptions.
        Main.main(new String[]{});
        assertTrue(true, "Main method returned without throwing any exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0");
        assertEquals(snakeGame.getHeadPosition().x, 3, "Head X should be 3");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head Y should be 2");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");

        snakeGame.changeDirection(Main.Direction.LEFT); // Attempting immediate LEFT should be ignored
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0");
        assertEquals(snakeGame.getHeadPosition().x, 4, "Head X should be 4");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head Y should be 2");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0");
        assertEquals(snakeGame.getHeadPosition().x, 3, "Head X should be 3");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head Y should be 2");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2");

        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        assertTrue(snakeGame.getScore() == 1, "Score should be 1");
        assertTrue(snakeGame.getHeadPosition().equals(new Main.Point(4, 2)), "Head should be at (4,2)");
        assertTrue(snakeGame.getSnakeLength() == 3, "Snake length should be 3");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
    }

    @Test
    public void testCollisionDetection() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and game over

        assertTrue(snakeGame.isGameOver(), "Game should be over due to wall collision");

        snakeGame.reset();
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        snakeGame.setDirection(Main.Direction.DOWN); // Change direction to DOWN
        snakeGame.move(); // Move DOWN from (3,2) to (3,3)
        snakeGame.setDirection(Main.Direction.LEFT); // Change direction to LEFT
        snakeGame.move(); // Move LEFT from (3,3) to (2,3)
        snakeGame.setDirection(Main.Direction.UP);   // Change direction to UP
        snakeGame.move(); // Move UP from (2,3) to (2,2), hit itself and game over

        assertTrue(snakeGame.isGameOver(), "Game should be over due to self collision");
    }

    @Test
    public void testSetFoodInvalidCoordinates() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, 0), "Should throw IllegalArgumentException for out of bounds X");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0), "Should throw IllegalArgumentException for out of bounds X");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, -1), "Should throw IllegalArgumentException for out of bounds Y");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(0, 5), "Should throw IllegalArgumentException for out of bounds Y");
    }

    @Test
    public void testSetFoodOnSnake() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2), "Should throw IllegalArgumentException for food overlapping with snake");
    }

    @Test
    public void testMoveAfterGameOver() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and game over

        assertTrue(snakeGame.isGameOver(), "Game should be over");

        snakeGame.move(); // Attempting move after game over should do nothing
        assertTrue(snakeGame.getHeadPosition().equals(new Main.Point(5, 2)), "Head should remain at (5,2)");
    }

    @Test
    public void testInitialSetup() {
        assertEquals(snakeGame.getSnakeLength(), 2, "Initial snake length should be 2");
        assertEquals(snakeGame.getScore(), 0, "Initial score should be 0");
        assertEquals(snakeGame.getHeadPosition().x, 2, "Head X should be 2");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head Y should be 2");
        assertFalse(snakeGame.isGameOver(), "Game should not be over initially");
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and game over

        assertTrue(snakeGame.getHeadPosition().equals(new Main.Point(5, 2)), "Head should be at (5,2)");
        assertTrue(snakeGame.getScore() == 0, "Score should be 0");
        assertTrue(snakeGame.getSnakeLength() == 2, "Snake length should be 2");
        assertTrue(snakeGame.isGameOver(), "Game should be over");

        snakeGame.reset();

        assertFalse(snakeGame.isGameOver(), "Game should be reset and not over");
        assertEquals(snakeGame.getScore(), 0, "Reset score should be 0");
        assertEquals(snakeGame.getHeadPosition().x, 2, "Reset head X should be 2");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Reset head Y should be 2");
        assertEquals(snakeGame.getSnakeLength(), 2, "Reset snake length should be 2");
    }
}