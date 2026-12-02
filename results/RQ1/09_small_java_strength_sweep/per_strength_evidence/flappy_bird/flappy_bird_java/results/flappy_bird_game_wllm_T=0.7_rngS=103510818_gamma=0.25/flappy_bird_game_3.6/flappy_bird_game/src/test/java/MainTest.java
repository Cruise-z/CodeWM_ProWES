
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        // Main.main does not change the state directly visible in this test scope
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY());
        assertEquals(Main.Game.INITIAL_VY, game.getVy());
        assertEquals(Main.Game.INITIAL_SCORE, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick(); // After one flap and one tick: vy=-4 and birdY=46
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        // Add pipe with gap [0, 10] at x=6, which is initially just to the right of the bird
        game.addPipeAt(6, 0, 10);
        // After one tick: pipe moves to x=5, birdY becomes 51, which is outside the gap
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(Main.Game.BIRD_X, game.getBirdX()); // 5
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Add pipe with safe gap [0, 100] at x=5, which is initially just to the left of the bird
        game.addPipeAt(5, 0, 100);
        // After two ticks: pipe's leading edge moves past bird and score becomes 1
        game.tick(); // After first tick: pipe.x=3 and game.getScore()=0
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        // After second tick: pipe.x=3 and game.getScore()=1 as the pipe now trails behind the bird
        game.tick(); 
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
        // Additional tick should not increase the score again for the same pipe
        game.tick(); 
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
    }
}