import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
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
        assertTrue(game.isGameOver(), "With addPipeAt(6,0,10) and one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) and one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick: pipe's trailing edge is 6, score remains 0
        game.tick(); // Second tick: pipe's trailing edge is 5, score becomes 1
        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After two ticks, gameOver should be false");
        assertEquals(53, game.getBirdY(), "After two ticks, birdY should progress to 53");
    }
}