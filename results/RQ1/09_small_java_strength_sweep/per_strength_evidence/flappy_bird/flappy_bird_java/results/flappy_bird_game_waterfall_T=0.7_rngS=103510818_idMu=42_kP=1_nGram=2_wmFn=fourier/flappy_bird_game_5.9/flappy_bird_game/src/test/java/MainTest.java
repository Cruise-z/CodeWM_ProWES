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
        assertEquals(46, game.getBirdY(), "Bird Y position should be 46 after one tick with initial vy=-5 and gravity +1");
    }

    @Test
    public void testCollisionInclusive() {
        // This test ensures that collision detection is inclusive at both pipe edges and gap boundaries
        // Adding a pipe at x=6 with a gap from 0 to 10, ticking once should cause the bird to collide with the pipe
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over after bird collides with pipe");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after one tick with initial vy=0 and gravity +1");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // This test ensures that scoring occurs exactly when a pipe's trailing edge equals the bird's X position
        // Adding a pipe at x=5 with a large gap, ticking twice should increment the score exactly once
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "Score should remain 0 after the first tick as the trailing edge hasn't passed the bird");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(50, game.getBirdY(), "Bird Y position should be 50 after the first tick with initial vy=0 and gravity +1");
        game.tick();
        assertEquals(1, game.getScore(), "Score should be 1 after the second tick as the trailing edge has passed the bird");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(51, game.getBirdY(), "Bird Y position should be 51 after the second tick with initial vy=-1 and gravity +1");
    }
}