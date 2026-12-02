
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        // This test checks that Main.main returns normally and initializes a Game correctly.
        // Since Main.main includes some prints, it's important to ensure that it runs without errors.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main threw an exception", e);
        }

        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "birdX should be initialized to 5");
        assertEquals(50, game.getBirdY(), "birdY should be initialized to 50");
        assertEquals(0, game.getVy(), "vy should be initialized to 0");
        assertEquals(0, game.getScore(), "score should be initialized to 0");
        assertFalse(game.isGameOver(), "gameOver should be initialized to false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be initialized to 0");
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "vy should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one flap and one tick");
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "gameOver should be true after adding pipe and one tick with collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after one tick with collision");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after one tick with collision");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick, pipe's trailing edge at 6, birdY progresses from 50 to 51
        assertEquals(0, game.getScore(), "score should be 0 after first tick, pipe's trailing edge not yet at birdX");
        game.tick(); // Second tick, pipe's trailing edge at 5, birdY progresses from 51 to 53
        assertEquals(1, game.getScore(), "score should be 1 after second tick, pipe's trailing edge at birdX with safe gap");
        assertFalse(game.isGameOver(), "gameOver should be false after scoring, birdY within the gap");
    }
}