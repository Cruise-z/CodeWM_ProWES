
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main Game = new Main().new Game();
        assertEquals(5, Game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(50, Game.getBirdY(), "Initial bird Y-coordinate should be 50");
        assertEquals(0, Game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, Game.getScore(), "Initial score should be 0");
        assertFalse(Game.isGameOver(), "Game should not be over initially");
        assertEquals(0, Game.getPipeCount(), "No pipes should be added initially");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main().new Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Vy should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y-coordinate should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main().new Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over as the bird collides with the pipe");
        assertEquals(51, game.getBirdY(), "Bird Y-coordinate should be 51 after pipe move and collision");
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main().new Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertFalse(game.isGameOver(), "Game should not be over as the bird is above the pipe during the first tick");
        assertEquals(0, game.getScore(), "Score should remain 0 after first tick where pipe trailing edge hasn't crossed");

        game.tick();
        assertFalse(game.isGameOver(), "Game should not be over as the bird is above the pipe during the second tick");
        assertEquals(1, game.getScore(), "Score should be 1 after pipe trailing edge crosses the bird");
        assertEquals(53, game.getBirdY(), "Bird Y-coordinate should progress accordingly");
    }
}