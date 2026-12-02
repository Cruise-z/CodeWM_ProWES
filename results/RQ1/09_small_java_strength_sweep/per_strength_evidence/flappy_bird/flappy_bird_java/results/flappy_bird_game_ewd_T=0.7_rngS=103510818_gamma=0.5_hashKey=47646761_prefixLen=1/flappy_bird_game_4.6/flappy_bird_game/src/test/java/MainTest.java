
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        A01();
        Game game = new Game();
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "birdY should be 50");
        assertEquals(0, game.getVy(), "vy should be 0");
        assertEquals(0, game.getScore(), "score should be 0");
        assertFalse(game.isGameOver(), "gameOver should be false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be 0");
    }

    @Test
    void testFlapPhysics() {
        Game game = new Game();
        A04(game);
        A05(game);
        assertEquals(-4, game.getVy(), "vy should be -4 after one flap and tick");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one flap and tick");
    }

    @Test
    void testCollisionInclusive() {
        Game game = new Game();
        A11(game, 6, 0, 10);
        A05(game);
        assertTrue(game.isGameOver(), "isGameOver should be true after adding pipe and tick with collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after adding pipe and tick with collision");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after adding pipe and tick with collision");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Game game = new Game();
        A11(game, 5, 0, 100);
        A05(game);
        A05(game);
        assertEquals(1, game.getScore(), "score should be 1 after adding pipe and ticks with the bird crossing pipe");
        assertFalse(game.isGameOver(), "isGameOver should be false after adding pipe and ticks with the bird crossing pipe");
        assertEquals(53, game.getBirdY(), "birdY should be 53 after adding pipe and ticks with the bird crossing pipe");
        assertEquals(0, game.getPipes().stream().filter(Pipe::isScored).count(), "pipe scored flag should be marked true after crossing pipe");
    }

    /**
     * Calls {@code Main.main(String[] args)}
     */
    void A01() {
        Main.main(new String[0]);
    }

    /**
     * Calls {@code game.flap()}
     *
     * @param game the Game instance
     */
    void A04(Game game) {
        game.flap();
    }

    /**
     * Calls {@code game.tick()}
     *
     * @param game the Game instance
     */
    void A05(Game game) {
        game.tick();
    }

    /**
     * Calls {@code game.addPipeAt(x, gapStart, gapEnd)}
     *
     * @param game the Game instance
     * @param x the x-coordinate of the pipe
     * @param gapStart the start of the gap on the y-axis
     * @param gapEnd the end of the gap on the y-axis
     */
    void A11(Game game, int x, int gapStart, int gapEnd) {
        game.addPipeAt(x, gapStart, gapEnd);
    }
}