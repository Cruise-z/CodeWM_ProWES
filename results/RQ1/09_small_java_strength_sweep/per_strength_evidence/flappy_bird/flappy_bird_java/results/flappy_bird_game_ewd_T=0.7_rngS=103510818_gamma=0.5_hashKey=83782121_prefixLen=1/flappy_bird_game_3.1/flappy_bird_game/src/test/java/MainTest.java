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
        Main.main(new String[0]);  // Call to ensure no exception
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
        assertEquals(-4, game.getVy(), "After flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to x=5 on next tick
        game.tick();
        assertTrue(game.isGameOver(), "After adding a pipe at x=6 with gap [0, 10] and ticking once, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After adding a pipe at x=6 with gap [0, 10] and ticking once, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Trailing edge will reach birdX=5 on second tick
        game.tick();
        assertEquals(0, game.getScore(), "After adding a pipe at x=5 with gap [0, 100] and ticking once, score should remain 0");
        assertFalse(game.isGameOver(), "After adding a pipe at x=5 with gap [0, 100] and ticking once, gameOver should be false");
        assertEquals(51, game.getBirdY(), "After adding a pipe at x=5 with gap [0, 100] and ticking once, birdY should be 51");

        game.tick();
        assertEquals(1, game.getScore(), "After adding a pipe at x=5 with gap [0, 100] and ticking twice, score should be 1");
        assertFalse(game.isGameOver(), "After adding a pipe at x=5 with gap [0, 100] and ticking twice, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "After adding a pipe at x=5 with gap [0, 100] and ticking twice, birdY should progress to 53");
    }
}