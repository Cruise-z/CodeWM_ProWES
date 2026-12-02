
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        // This test checks that Main.main returns normally and initializes a Game correctly.
        // Since Main.main includes some prints, it's important to ensure that it runs without errors.
        // This test primarily ensures that no exception is thrown.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions");
        }

        // Verify initial state after construction
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    void testFlapPhysics() {
        // This test checks that flap sets vy to -5 and a single tick applies gravity, updating birdY.
        Main.Game game = new Main.Game();
        game.flap();
        assertEquals(-5, game.getVy(), "vy should be -5 after flap");

        game.tick();
        assertEquals(-4, game.getVy(), "vy should be -4 after one tick (initial -5 + gravity +1)");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one tick (initial 50 + (-5 + (-4)) = 50 + (-9) + 5 = 46");
    }

    @Test
    void testCollisionInclusive() {
        // This test checks that a pipe collides with the bird if birdY is outside the gap when the pipe's edge reaches the birdX.
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);

        game.tick();
        assertTrue(game.isGameOver(), "gameOver should be true after one tick with collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after one tick (initial 50 + (-0 + (-1)) = 51)");
        assertEquals(5, game.getBirdX(), "birdX should be 5, overlapping with the pipe");
        assertEquals(0, game.getScore(), "score should be 0 after collision");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        // This test checks that a pipe scores once when its trailing edge equals birdX after movement.
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);

        game.tick();
        assertEquals(0, game.getScore(), "score should be 0 after one tick with pipe trailing edge at 6");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after one tick (initial 50 + (-0 + (-1)) = 51)");

        game.tick();
        assertEquals(1, game.getScore(), "score should be 1 after two ticks with pipe trailing edge at 5");
        assertEquals(53, game.getBirdY(), "birdY should be 53 after two ticks (initial 51 + (-1 + (-1)) = 53)");
        assertFalse(game.isGameOver(), "gameOver should be false after scoring");
    }
}