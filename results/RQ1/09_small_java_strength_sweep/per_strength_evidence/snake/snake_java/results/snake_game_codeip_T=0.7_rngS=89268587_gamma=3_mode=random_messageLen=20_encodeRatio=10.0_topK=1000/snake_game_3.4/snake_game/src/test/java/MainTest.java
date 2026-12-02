// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes normally without exceptions.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main threw an exception: " + e.getMessage());
        }
        // Additional checks can be done here if there are any stateful side effects.
        // Since the main method is deterministic and should not alter any persistent global state,
        // we assert that no exceptions occur and the method returns.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Initial setup and state checks
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Change direction to LEFT (immediate opposite of RIGHT)
        game.changeDirection(Main.Direction.LEFT);

        // Verify that direction was not changed
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Move snake in current direction
        game.move();

        // Verify that head moved correctly and state remains
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Another move to verify correct position (3,2)
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial setup and state checks
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(0, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Place food at (3,2)
        game.setFoodPosition(3, 2);

        // Verify food is set
        assertEquals(new Main.Point(3, 2), game.food);

        // Move snake to (3,2), consume food
        game.move();

        // Verify that food was consumed, score increased, length grew, game is still ongoing
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertEquals(1, game.getScore());
        assertEquals(false, game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}