import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "birdY should be 50");
        assertEquals(0, game.getVy(), "vy should be 0");
        assertEquals(0, game.getScore(), "score should be 0");
        assertFalse(game.isGameOver(), "gameOver should be false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "vy should be -4 after one flap and tick");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after one flap and tick");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "gameOver should be true after one tick with collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after one tick with collision");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after one tick with collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "score should be 1 after two ticks with the pipe passing the bird");
        assertFalse(game.isGameOver(), "gameOver should be false after two ticks with the pipe passing the bird");
        assertEquals(53, game.getBirdY(), "birdY should be 53 after two ticks with the pipe passing the bird");
    }
}