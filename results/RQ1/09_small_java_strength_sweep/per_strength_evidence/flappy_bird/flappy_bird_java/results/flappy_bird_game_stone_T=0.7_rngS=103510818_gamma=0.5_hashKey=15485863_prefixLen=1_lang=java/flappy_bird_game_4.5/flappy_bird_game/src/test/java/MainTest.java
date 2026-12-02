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
        assertEquals(5, game.getBirdX(), "Bird X should be 5 at initialization");
        assertEquals(50, game.getBirdY(), "Bird Y should be 50 at initialization");
        assertEquals(0, game.getVy(), "Bird vertical velocity Y should be 0 at initialization");
        assertEquals(0, game.getScore(), "Score should be 0 at initialization");
        assertFalse(game.isGameOver(), "Game should not be over at initialization");
        assertEquals(0, game.getPipeCount(), "Pipe count should be 0 at initialization");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Initial vy = -5
        game.tick(); // vy = -4, birdY = 46
        assertEquals(-4, game.getVy(), "Bird vertical velocity Y should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick(); // Pipe moves to x=5, birdY=51, birdX=5, collision expected
        assertTrue(game.isGameOver(), "Game should be over due to collision");
        assertEquals(5, game.getBirdX(), "Bird X should be 5 after collision tick");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after collision tick");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // Pipe's trailing edge is 6, score should be 0
        game.tick(); // Pipe's trailing edge is 5, score should be 1, birdY progresses 50->51->53
        assertEquals(1, game.getScore(), "Score should be 1 after two ticks");
        assertFalse(game.isGameOver(), "Game should not be over after scoring");
        assertEquals(53, game.getBirdY(), "Bird Y should be 53 after two ticks");
    }
}