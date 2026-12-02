import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        // This test ensures that Main.main returns without any exceptions and that a new Game object has the correct initial state.
        Main.main(new String[]{});
        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "Pipe count should be 0 initially");
    }

    @Test
    public void testFlapPhysics() {
        // This test ensures that flapping sets the velocity correctly and one tick applies gravity and updates the position as expected.
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "Velocity should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y position should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        // This test ensures that collision is detected correctly when the bird overlaps a pipe and is outside the gap.
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "Game should be over after bird collides with pipe");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after one tick");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // This test ensures that the score is incremented correctly when a pipe's trailing edge crosses the bird's position.
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assertEquals(1, game.getScore(), "Score should be 1 after the pipe's trailing edge crosses the bird");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(53, game.getBirdY(), "Bird Y position should be 53 after two ticks");
    }
}