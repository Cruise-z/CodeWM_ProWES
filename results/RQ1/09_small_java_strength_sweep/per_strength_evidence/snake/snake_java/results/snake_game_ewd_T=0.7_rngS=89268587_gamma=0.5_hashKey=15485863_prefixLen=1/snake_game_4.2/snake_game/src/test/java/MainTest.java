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
        snakeGame.reset(); // Reset the game to ensure a clean starting state
    }

    @Test
    public void testMainEntrypoint() {
        // The main method runs some basic game logic and shouldn't cause any issues
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)

        assertFalse(snakeGame.isGameOver()); // First move is valid
        assertEquals(1, snakeGame.getScore());
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength());

        snakeGame.changeDirection(Main.Direction.LEFT); // Attempt immediate LEFT, ignored
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2)

        assertFalse(snakeGame.isGameOver()); // Movement continues, game not over yet
        assertEquals(1, snakeGame.getScore());
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2), not eating food
        assertFalse(snakeGame.isGameOver()); // First move is valid
        assertEquals(0, snakeGame.getScore());
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength());

        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        assertFalse(snakeGame.isGameOver()); // Move successful, food was eaten
        assertEquals(1, snakeGame.getScore());
        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(3, snakeGame.getSnakeLength()); // Snake grows in length

        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game
        assertTrue(snakeGame.isGameOver()); // Last move results in game over
        assertEquals(1, snakeGame.getScore());
    }

    @Test
    public void testSetFoodPosition() {
        snakeGame.setFoodPosition(4, 2); // Valid placement, food should be set
        assertEquals(new Main.Point(4, 2), snakeGame.food);

        assertThrows(IllegalArgumentException.class, () ->
                snakeGame.setFoodPosition(-1, 0)); // Out of bound, expect exception
        assertThrows(IllegalArgumentException.class, () ->
                snakeGame.setFoodPosition(5, 0)); // Out of bound, expect exception
        assertThrows(IllegalArgumentException.class, () ->
                snakeGame.setFoodPosition(2, 2)); // Occupied by tail, expect exception
        assertThrows(IllegalArgumentException.class, () ->
                snakeGame.setFoodPosition(1, 2)); // Occupied by head, expect exception
    }

    @Test
    public void testCollisionDetection() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2), not eating food
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        assertTrue(snakeGame.isGameOver()); // Last move results in game over due to wall collision

        snakeGame.reset();
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2), not eating food
        snakeGame.setFoodPosition(2, 2); // Place food in the initial head position

        snakeGame.move(); // Move RIGHT from (3,2) back to (2,2), eat own tail
        assertTrue(snakeGame.isGameOver()); // Last move results in game over due to self collision

        snakeGame.reset();
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2), not eating food
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,3), valid move not hitting anything

        assertFalse(snakeGame.isGameOver()); // Last move valid, game not over yet

        snakeGame.move(); // Move RIGHT from (5,3) out of bound, game over due to wall collision

        assertTrue(snakeGame.isGameOver()); // Last move results in game over due to wall collision
    }

    @Test
    public void testGameReset() {
        snakeGame.setFoodPosition(4, 2); // Place food at (4,2)

        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2), not eating food
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2), eat food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2), hit wall and end game

        assertTrue(snakeGame.isGameOver()); // Last move results in game over due to wall collision

        snakeGame.reset();

        assertFalse(snakeGame.isGameOver()); // Game reset, game not over anymore
        assertEquals(0, snakeGame.getScore());
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength()); // Body size resets to 2 segments
        assertEquals(null, snakeGame.food); // Food is cleared
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
    }
}