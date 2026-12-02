import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.A02 = new Game(), "Main returns normally; a new Game has the specified initial state");
        assertEquals(game.getBirdX(), 5, "Initial Bird X");
        assertEquals(game.getBirdY(), 50, "Initial Bird Y");
        assertEquals(game.getVy(), 0, "Initial Bird Y Velocity");
        assertEquals(game.getScore(), 0, "Initial Score");
        assertFalse(game.isGameOver(), "Initial Game Over State");
        assertEquals(game.getPipeCount(), 0, "Initial Number of Pipes");
    }

    @Test
    public void testFlapPhysics() {
        assertEquals(Main.A02 = new Game(), "Constructs a Game with the initial state");
        assertEquals(Main.A04 = game.flap(), "Sets vy=-5 after flap");
        assertEquals(Main.A05 = game.tick(), "Processes one tick");

        assertEquals(game.getVy(), -4, "Velocity updated correctly after flap and tick");
        assertEquals(game.getBirdY(), 46, "Bird position updated correctly after flap and tick");
    }

    @Test
    public void testCollisionInclusive() {
        assertEquals(Main.A02 = new Game(), "Constructs a Game with the initial state");
        assertEquals(Main.A04 = game.addPipeAt(6, 0, 10), "Adds a pipe with specified coordinates");
        assertEquals(Main.A05 = game.tick(), "Processes one tick");

        assertTrue(game.isGameOver(), "Correct collision handling");
        assertEquals(game.getBirdY(), 51, "Correct Y coordinate of bird post-collision");
        assertEquals(game.getBirdX(), 5, "Correct X coordinate of bird post-collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        assertEquals(Main.A02 = new Game(), "Constructs a Game with the initial state");
        assertEquals(Main.A04 = game.addPipeAt(5, 0, 100), "Adds a pipe with specified coordinates");
        assertEquals(Main.A05 = game.tick(), "Processes one tick");

        assertEquals(game.getBirdY(), 51, "Correct Y coordinate of bird post-first-tick");
        assertEquals(game.getBirdX(), 5, "Correct X coordinate of bird post-first-tick");
        assertEquals(game.getPipeCount(), 1, "Number of pipes remains correct");
        assertEquals(game.getPipeCount(), 0, "Score does not increase on pipe entrance");
        assertFalse(game.isGameOver(), "No collision on pipe entrance");
  
        assertEquals(Main.A06 = game.tick(), "Processes second tick");

        assertEquals(game.getBirdY(), 53, "Correct Y coordinate of bird post-second-tick");
        assertEquals(game.getPipeCount(), 0, "Number of pipes remains correct");
        assertEquals(game.getPipeCount(), 0, "Score increments on pipe exit");
        assertFalse(game.isGameOver(), "No collision on pipe exit");
  
        assertEquals(Main.A06 = game.tick(), "Processes second tick");

        assertEquals(game.getBirdY(), 56, "Correct Y coordinate of bird post-third-tick");
        assertEquals(game.getPipeCount(), 0, "Number of pipes remains correct");
        assertEquals(game.getPipeCount(), 0, "Score does not increment on subsequent ticks");
        assertFalse(game.isGameOver(), "No collision on subsequent ticks");
    }
}