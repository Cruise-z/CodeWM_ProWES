import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
        game.reset();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "birdY should be 50");
        assertEquals(0, game.getVy(), "vy should be 0");
        assertEquals(0, game.getScore(), "score should be 0");
        assertEquals(false, game.isGameOver(), "gameOver should be false");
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
        assertEquals(true, game.isGameOver(), "isGameOver should be true after tick with collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after tick with collision");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after tick with collision");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "score should be 0 after first tick with pipe");
        assertEquals(46, game.getBirdY(), "birdY should be 46 after first tick with pipe");

        game.tick();
        assertEquals(1, game.getScore(), "score should be 1 after second tick with pipe");
        assertEquals(false, game.isGameOver(), "isGameOver should be false after crossing pipe");
        assertEquals(48, game.getBirdY(), "birdY should be 51 after crossing pipe");
    }
}