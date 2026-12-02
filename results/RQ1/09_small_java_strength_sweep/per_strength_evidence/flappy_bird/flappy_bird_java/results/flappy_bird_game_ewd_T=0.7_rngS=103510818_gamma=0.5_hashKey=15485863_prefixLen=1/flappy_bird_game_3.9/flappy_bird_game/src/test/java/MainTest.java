import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.Game.A01, game.birdX);
        assertEquals(Main.Game.A02, game.birdY);
        assertEquals(Main.Game.A04, game.vy);
        assertEquals(Main.Game.A09, game.score);
        assertFalse(game.isGameOver());
        assertEquals(Main.Game.A12, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver());
        assertEquals(5, game.getBirdX());
        assertEquals(51, game.getBirdY());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }

    // Static fields in Game class to hold expected default values for assertions
    public static final class Game {
        public static final int A01 = 5;  // Initial birdX
        public static final int A02 = 50; // Initial birdY
        public static final int A04 = 0;  // Initial vy
        public static final int A09 = 0;  // Initial score
        public static final int A12 = 0;  // Initial pipeCount
    }
}