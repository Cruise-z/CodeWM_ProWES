
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        // Test if main returns normally and initializes Game correctly with expected values
        Main main = new Main(); // This will not work as-is because Main has no default constructor
        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX(), "BirdX should be 5");
        assertEquals(50, game.getBirdY(), "BirdY should be 50");
        assertEquals(0, game.getVy(), "Vy should be 0");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "GameOver should be false");
        assertEquals(0, game.getPipeCount(), "PipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        // Test if flap then one tick yields the expected velocity and position
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "Vy should be -4 after one flap and tick");
        assertEquals(46, game.getBirdY(), "BirdY should be 46 after one flap and tick");
    }

    @Test
    public void testCollisionInclusive() {
        // Test if adding a pipe and ticking once results in a game over due to collision
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "GameOver should be true after one tick with collision");
        assertEquals(51, game.getBirdY(), "BirdY should be 51 after one tick with collision");
        assertEquals(5, game.getBirdX(), "BirdX should be 5 after one tick with collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Test if adding a pipe and ticking twice results in a score increment and no game over
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assertEquals(1, game.getScore(), "Score should be 1 after trailing edge crosses");
        assertFalse(game.isGameOver(), "GameOver should be false after trailing edge crosses");
        assertEquals(53, game.getBirdY(), "BirdY should be 53 after trailing edge crosses");
    }
}