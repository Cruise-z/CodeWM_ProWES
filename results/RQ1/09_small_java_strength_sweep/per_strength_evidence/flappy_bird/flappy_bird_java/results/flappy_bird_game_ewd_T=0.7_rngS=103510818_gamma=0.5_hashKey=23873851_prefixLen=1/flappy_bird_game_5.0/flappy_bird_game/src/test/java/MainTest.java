import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[0]); // This should return immediately without throwing or exiting

        // Verify the initial state of Game object created in setUp
        assertEquals(5, game.getBirdX(), "Bird's initial X position should be 5");
        assertEquals(50, game.getBirdY(), "Bird's initial Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity of Bird should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should be NOT game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe list size should be 0");

        // Reset should bring us back the same initial state
        game.reset();
        assertEquals(5, game.getBirdX(), "Bird's initial X position should be 5");
        assertEquals(50, game.getBirdY(), "Bird's initial Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity of Bird should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should be NOT game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe list size should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flop();  // Incorrect method name, should be flap
        game.tick();

        // Verify the effect after flapping once
        assertEquals(46, game.getBirdY(), "Bird's Y position should be decremented by flap + 1 gravity");
        assertEquals(4, game.getVy(), "Bird's vertical velocity after the tick with flap applied");

        // Additional tick test
        game.tick();
        assertEquals(50, game.getBirdY(), "Bird's Y position should be decremented by the updated vertical velocity after the tick with flap applied");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        // Verify collision inclusive conditions
        assertTrue(game.isGameOver(), "Bird should collide and gameOver must become true");
        assertEquals(5, game.getBirdX(), "Bird's x position should remain 5");
        assertEquals(51, game.getBirdY(), "Bird's Y position should be incremented by gravity");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        // Verify scoring when trailing edge crosses Bird's x position and no collision has occurred
        assertEquals(1, game.getScore(), "Score must increase when a pipe's trailing edge crosses Bird's x position");
        assertFalse(game.isGameOver(), "Bird should be in safe position, not gameOver");
    }

}