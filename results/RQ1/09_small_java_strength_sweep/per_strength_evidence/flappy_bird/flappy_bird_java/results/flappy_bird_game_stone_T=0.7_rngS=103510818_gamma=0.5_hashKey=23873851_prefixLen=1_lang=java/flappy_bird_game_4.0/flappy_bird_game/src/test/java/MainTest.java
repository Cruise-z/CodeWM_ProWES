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
        Main.main(new String[0]); // This should return immediately without throwing any exception
        game.reset();
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game over status should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vertical velocity after flap and one tick should be -4");
        assertEquals(46, game.getBirdY(), "Bird Y position after flap and one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over after pipe overlaps bird and bird Y position is outside the safe gap");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5 after collision check");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after collision check and one tick with gravity");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "Score should be incremented by 1 after pipe's trailing edge crosses bird X position");
        assertFalse(game.isGameOver(), "Game should not be over when trailing edge crosses and bird Y position is within the safe gap");
        assertEquals(53, game.getBirdY(), "Bird Y position should progress to 53 after two ticks");
    }
}