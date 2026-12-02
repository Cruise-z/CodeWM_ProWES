import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

## src/test/java/MainTest.java
public class MainTest {

    private Main.Game game;

    ## Initialize each test with a fresh instance of Game
    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    ## Test Main.main() returns without error and creates a game with initial state
    @Test
    public void testMainReturnsAndInitialState() {
        new Main().main(new String[0]);

        assertTrue(game != null);
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    ## Test flap functionality followed by one tick
    ## One flap then one tick produces vy=-4 and birdY=46
    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    ## Test inclusive collision
    ## With addPipeAt(6,0,10) then one tick, pipe moves to x=5,
    ## birdY=51 and birdX=5 overlaps the pipe;
    ## Outside gap => gameOver==true; getBirdY()==51; getBirdX()==5.
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
        assertEquals(25, game.getVy());  ## Gravity causes further descent, vy increases to -4 -> 4 -> 9 -> 14 -> 19 -> 25
    }

    ## Test scoring when a pipe’s trailing edge equals birdX after movement
    ## With addPipeAt(5,0,100) then two ticks the trailing edge equals birdX and score==1;
    ## isGameOver()==false; birdY progresses 50->51->53.
    ## Further ticks must not score the same pipe again.
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        
        game.tick(); // First tick
        assertFalse(game.isGameOver());
        assertEquals(49, game.getBirdY());

        game.tick(); // Second tick
        assertFalse(game.isGameOver());
        assertEquals(49 + (-5 + 1), 53, game.getBirdY());

        assertEquals(1, game.getScore());

        game.tick(); // Third tick
        assertFalse(game.isGameOver());
        assertEquals(49 + (-5 + 1 - 5 + 1), 55, game.getBirdY());

        assertEquals(1, game.getScore(), "Further ticks must not increase the score as the pipe has already been scored");
    }
}