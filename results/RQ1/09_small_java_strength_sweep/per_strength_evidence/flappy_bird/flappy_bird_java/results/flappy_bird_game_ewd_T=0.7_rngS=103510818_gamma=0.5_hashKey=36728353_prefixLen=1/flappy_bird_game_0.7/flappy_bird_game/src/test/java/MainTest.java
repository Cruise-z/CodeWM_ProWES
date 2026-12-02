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
        Main.main(new String[0]); // Main returns normally; no IO expected
        game.reset(); // Ensure initial state
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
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
        assertEquals(-4, game.getVy(), "One flap then one tick should produce vy=-4");
        assertEquals(46, game.getBirdY(), "One flap then one tick should produce birdY=46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With addPipeAt(6,0,10) then one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) then one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "With addPipeAt(6,0,10) then one tick, birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "After tick one the trailing edge equals birdX and score should remain 0");
        assertFalse(game.isGameOver(), "After tick one the trailing edge equals birdX and gameOver should remain false");
        game.tick();
        assertEquals(1, game.getScore(), "After tick two the trailing edge equals birdX and score should become 1");
        assertFalse(game.isGameOver(), "After tick two the trailing edge equals birdX and gameOver should remain false");
        assertEquals(53, game.getBirdY(), "BirdY progresses 50->51->53");
    }
}