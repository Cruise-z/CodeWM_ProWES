import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        // This test ensures that Main.main returns normally without any exceptions or side effects
        // It also checks that a newly created Game object has the correct initial state and an empty pipe list.
        Main.main(new String[]{});

        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initially game should not be over");
        assertEquals(0, game.getPipeCount(), "Initially there should be no pipes");
    }

    @Test
    public void testFlapPhysics() {
        // This test ensures that after calling flap, followed by tick, the velocity and position change correctly
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "After one flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        // This test ensures that collision detection is inclusive at both pipe edges and gap boundaries
        // It checks that after adding a pipe and one tick, the bird should be overlapping the pipe and the game should be over
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "Game should be over after one tick with collision");
        assertEquals(51, game.getBirdY(), "After one tick with collision, birdY should be 51");
        assertEquals(5, game.getBirdX(), "After one tick with collision, birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // This test ensures that scoring occurs exactly when a pipe's trailing edge equals the bird's x coordinate
        // It checks that after adding a pipe and two ticks, the score should increment and the game should not be over
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertFalse(game.isGameOver(), "Game should not be over after two ticks with no collision");
        assertEquals(53, game.getBirdY(), "After two ticks, birdY should be 53");
    }
}