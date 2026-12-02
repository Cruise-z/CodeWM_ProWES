import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        // This test ensures that Main.main returns normally without any exceptions or side effects
        // It also checks that a newly created Game object has the correct initial state and an empty pipe list.
        Main.main(new String[]{});

        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initially game should not be over");
        assertEquals(0, game.getPipeCount(), "Initially there should be no pipes");
    }

    @Test
    public void testFlapPhysics() {
        // This test ensures that flapping sets the velocity correctly and the next tick applies gravity and moves the bird accordingly
        Main.Game game = new Main.Game();
        game.flap();
        assertEquals(-5, game.getVy(), "Velocity should be -5 after flap");

        game.tick();
        assertEquals(-4, game.getVy(), "Velocity should increase to -4 after one tick due to gravity");
        assertEquals(46, game.getBirdY(), "Bird Y position should be 46 after one tick");
    }

    @Test
    public void testCollisionInclusive() {
        // This test ensures that collision detection works correctly and sets gameOver to true when the bird overlaps a pipe outside the gap
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "There should be one pipe added");

        game.tick();
        assertTrue(game.isGameOver(), "Game should be over because the bird overlaps the pipe outside the gap");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after one tick");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // This test ensures that scoring works correctly when a pipe's trailing edge crosses the bird's position
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "There should be one pipe added");

        game.tick();
        assertEquals(0, game.getScore(), "Score should remain 0 after the first tick as the trailing edge hasn't crossed yet");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after the first tick");

        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after the second tick as the trailing edge has crossed");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(53, game.getBirdY(), "Bird Y position should be 53 after the second tick");
    }
}