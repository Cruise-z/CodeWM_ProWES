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
        Main.main(new String[0]); // This should return immediately without IO
        game = new Main.Game();   // Reset game state
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should not be game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game = new Main.Game();   // Reset game state
        game.flap();              // Apply a flap
        game.tick();              // Apply one game tick
        assertEquals(-4, game.getVy(), "Vertical velocity after flapping once should be -4");
        assertEquals(46, game.getBirdY(), "Bird Y position should be 46 after flapping once and one game tick");
    }

    @Test
    public void testCollisionInclusive() {
        game = new Main.Game();   // Reset game state
        game.addPipeAt(6, 0, 10); // Add a pipe with gap [0, 10] starting at x=6
        game.tick();              // Apply one game tick
        assertTrue(game.isGameOver(), "Bird should collide and cause gameOver to be true");
        assertEquals(5, game.getBirdY(), "Bird Y position should be 51 after the tick causing collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game = new Main.Game();   // Reset game state
        game.addPipeAt(5, 0, 100); // Add a pipe with gap [0, 100] starting at x=5
        game.tick();               // Apply one game tick
        game.tick();               // Apply second game tick
        assertEquals(1, game.getScore(), "Score should be 1 after the trailing edge crosses the bird and the tick causing collision fails");
        assertFalse(game.isGameOver(), "Bird should pass under the safe gap and not trigger gameOver");
    }
}