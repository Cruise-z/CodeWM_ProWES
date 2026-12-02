import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{}); // Call main to ensure no exceptions

        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Flap sets immediate vertical velocity
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");

        game.tick();
        assertEquals(-4, game.getVy(), "After one tick, vy should increase by 1 to -4");
        assertEquals(46, game.getBirdY(), "After one tick, birdY should increase by 1*vy to 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to x=5 on next tick
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");

        game.tick();
        assertTrue(game.isGameOver(), "After overlapping with pipe but not in the gap, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY becomes 51");
        assertEquals(5, game.getBirdX(), "BirdX remains at 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe trailing edge reaches x=5 on next two ticks
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");

        game.tick();
        assertEquals(51, game.getBirdY(), "After first tick, birdY becomes 51");
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe leading edge should be x=6");
        assertEquals(0, game.getScore(), "After first tick, score should not yet be incremented since pipe trailing edge not crossed yet");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After second tick, pipe leading edge should now be x=5");
        assertEquals(5, game.pipes.get(0).gapStart, "After second tick, pipe gapStart should remain 5");
        assertEquals(1, game.getScore(), "After bird crosses pipe trailing edge, score should now increment to 1");
        assertFalse(game.isGameOver(), "After scoring, gameOver state should remain false since bird still within pipe gap");

        assertEquals(53, game.getBirdY(), "After second tick, birdY becomes 51 then 52 then 53 with vy=1");
    }
}