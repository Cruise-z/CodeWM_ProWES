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
        Main.main(new String[0]); // Call main to ensure no exceptions

        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Sets vy to -5 immediately
        assertEquals(-5, game.getVy(), "Flap sets vy to -5 immediately");

        game.tick();
        assertEquals(-4, game.getVy(), "One flap then one tick should result in vy=-4");
        assertEquals(46, game.getBirdY(), "One flap then one tick should result in birdY=46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to x=5 on next tick
        game.tick();

        assertTrue(game.isGameOver(), "After one tick with addPipeAt(6, 0, 10), bird overlaps with pipe outside gap, so gameOver should be true");
        assertEquals(51, game.getBirdY(), "After one tick with addPipeAt(6, 0, 10), birdY should progress from 50 to 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain at fixed value 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe moves to trailing edge x=5 on next tick
        game.tick();
        assertEquals(0, game.getScore(), "After first tick with addPipeAt(5, 0, 100), trailing edge should not yet cross birdX, so score should remain 0");

        game.tick();
        assertEquals(1, game.getScore(), "After second tick with addPipeAt(5, 0, 100), trailing edge should cross birdX, so score should increase by 1");
        assertFalse(game.isGameOver(), "After scoring, bird still within pipe gap, so gameOver should remain false");
        assertEquals(51, game.getBirdY(), "After first tick, birdY progressed from 50 to 51");
        assertEquals(53, game.getBirdY(), "After second tick, birdY progressed from 51 to 53");

        game.tick();
        assertEquals(1, game.getScore(), "Further ticks after scoring same pipe do not increase score again");
    }
}