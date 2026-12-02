import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

## src/test/java/MainTest.java
class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        game = new Main.Game();
    }

    @Test
    void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    void testFlapPhysics() {
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        game.tick(); // Second tick

        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }
}