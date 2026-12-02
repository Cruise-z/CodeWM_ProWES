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
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Sets vy to -5
        game.tick(); // Apply gravity (+1 to vy) and bird movement (birdY += vy)
        
        assertEquals(-4, game.getVy(), "After flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to 5, bird overlaps and outside gap
        game.tick();
        
        assertTrue(game.isGameOver(), "After adding a pipe at (6,0,10) and one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After adding a pipe at (6,0,10) and one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe moves to 5, then 3, bird crosses the pipe
        game.tick();
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress from 50 to 51");

        assertEquals(0, game.getScore(), "After first tick, score should remain 0 as pipe's tail is at 5");
        
        game.tick();
        assertEquals(1, game.getScore(), "After second tick, birdX and pipe's tail are at 5, so score should increase to 1");
        assertFalse(game.isGameOver(), "After passing a pipe, gameOver state should remain false");
        assertEquals(53, game.getBirdY(), "After second tick, birdY should progress from 51 to 53");

        game.tick();
        assertEquals(1, game.getScore(), "After third tick, birdX and pipe's tail are not overlapping, so score should remain 1");
        assertFalse(game.isGameOver(), "After third tick, gameOver state should remain false");
    }
}