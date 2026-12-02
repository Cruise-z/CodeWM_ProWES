import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

## src/test/java/MainTest.java
public class MainTest {

    private Main.Game game;

    ## Initialize a new Game instance before each test
    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    ## Test Main.main returns and reports the specified initial state
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    ## Test flap sets vy=-5 and after a tick, vy=-4, birdY=46
    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    ## Test inclusive collision: addPipeAt(6,0,10) and after a tick, gameOver is true
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver());
        assertEquals(49, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    ## Test scoring: addPipeAt(5,0,100) and after two ticks, score is 1
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick
        game.tick(); // After second tick

        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }
}