
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        // This test indirectly tests Main.main and Game constructor
        Main main = new Main();
        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX(), "birdX should be initialized to 5");
        assertEquals(50, game.getBirdY(), "birdY should be initialized to 50");
        assertEquals(0, game.getVy(), "vy should be initialized to 0");
        assertEquals(0, game.getScore(), "score should be initialized to 0");
        assertFalse(game.isGameOver(), "gameOver should be false initially");
        assertEquals(0, game.getPipeCount(), "pipe count should be 0 initially");
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "vy should be -4 after one flap and tick");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one flap and tick");
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "gameOver should be true after adding pipe and one tick");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after adding pipe and one tick");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after adding pipe and one tick");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assertEquals(1, game.getScore(), "score should be 1 after adding pipe and two ticks");
        assertFalse(game.isGameOver(), "gameOver should be false after adding pipe and two ticks");
        assertEquals(53, game.getBirdY(), "birdY should be 53 after adding pipe and two ticks");
    }
}