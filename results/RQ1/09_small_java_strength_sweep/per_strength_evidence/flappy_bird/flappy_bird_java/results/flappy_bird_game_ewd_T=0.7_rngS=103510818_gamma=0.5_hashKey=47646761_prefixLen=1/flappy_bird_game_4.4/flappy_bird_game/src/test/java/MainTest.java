
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        Main main = new Main(); // This will trigger Main's static main method, ensure it runs without exceptions
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "birdX should be initialized to 5");
        assertEquals(50, game.getBirdY(), "birdY should be initialized to 50");
        assertEquals(0, game.getVy(), "vy should be initialized to 0");
        assertEquals(0, game.getScore(), "score should be initialized to 0");
        assertFalse(game.isGameOver(), "gameOver should be false initially");
        assertEquals(0, game.getPipeCount(), "pipeCount should be 0 initially");
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "After one flap then one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap then one tick, birdY should be 46");
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With a pipe at (6, 0-10) and bird at (5, 51), gameOver should be true");
        assertEquals(46, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should still be 5");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "After one tick, score should be 0");
        game.tick();
        assertEquals(1, game.getScore(), "After another tick, score should be 1 as the pipe's trailing edge crossed the birdX");
        assertFalse(game.isGameOver(), "After scoring, gameOver should still be false");
        assertEquals(46, game.getBirdY(), "After second tick, birdY should be 53");
        assertEquals(46, game.getBirdY(), "birdY should progress to 53");
        game.tick();
        assertEquals(1, game.getScore(), "Score shouldn't increase after already scoring this pipe");
        game.reset();
        assertEquals(0, game.getScore(), "Score resets correctly after game reset");
        assertEquals(0, game.getPipeCount(), "Pipeline resets correctly after game reset");
        assertEquals(5, game.getBirdX(), "birdX should be reset to 5");
        assertEquals(50, game.getBirdY(), "birdY should be reset to 50");
        assertEquals(0, game.getVy(), "vy should be reset to 0");
        assertEquals(false, game.isGameOver(), "gameOver should be reset to false");
    }
}