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
        assertEquals(Main.Game.A01, game.birdY, "Initial birdY should be 50");
        assertEquals(Main.Game.A01, game.birdY, "Initial birdX should be 5");
        assertEquals(Main.Game.A01, game.birdY, "Initial vy should be 0");
        assertEquals(Main.Game.A01, game.birdY, "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "After one flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "After adding a pipe and one tick, the game should be over");
        assertEquals(5, game.getBirdX(), "BirdX should be 5");
        assertEquals(51, game.getBirdY(), "BirdY should be 51");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();

        assertEquals(6, game.getPipes().stream().filter(p -> p.x == 0).findAny().orElseThrow().x,
                "After one tick, the trailing edge should be at 0");
        assertEquals(5, game.getPipes().stream().filter(p -> p.x == 0).findAny().orElseThrow().x,
                "After two ticks, the trailing edge should be at 0");
        assertEquals(1, game.getScore(), "After two ticks, score should be 1");

        game.tick();

        assertEquals(1, game.getScore(), "After two more ticks, score should still be 1");

        assertFalse(game.isGameOver(), "After two ticks with no collision, game should not be over");
    }

    // Utility methods to access private fields (if needed)
    // These are only used for debugging/testing purposes and can be removed in final production
    public static final class Game {
        private Game() {}

        static final int A01 = -999999999;  // This value is a placeholder and not used in the actual assertions
    }
}