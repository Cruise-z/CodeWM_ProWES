
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new game before each test
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        // No assertions needed for main as it should only instantiate Game
        // This test ensures that the main method runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testFlapPhysics() {
        // Initial bird state: birdY=50, vy=0
        // After one flap, vy=-5
        // After one tick: vy=-4, birdY=46
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        // Add a pipe with x=6, gap=[0,10]
        // After one tick: pipe.x=5, birdY=51, birdX=5
        // Since birdY is outside the gap, game should be over
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(Main.Game.BIRD_X, game.getBirdX()); // birdX=5
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Add a pipe with x=5, gap=[0,100]
        // After two ticks: pipe.x ends at x=3, trailing edge at x=5
        // Score should be 1 after second tick, game not over, birdY increases from 50 -> 51 -> 53
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick: birdY=51, trailing edge of the pipe=4
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        game.tick(); // After second tick: birdY=53, trailing edge of the pipe=3
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
    }
}