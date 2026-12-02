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

    ## Test Main.main() returns without reading input or opening a GUI.
    ## This is more of an integration test as the function doesn't perform any operations that can be tested.
    ## It's more about ensuring the function exists and is accessible without errors.
    ## However, since it does nothing, there is no specific assertion we can make here.
    ## We just ensure it does not throw any exceptions.
    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        game = new Main.Game();
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    ## Test flap sets vy=-5 and verify the effect after one tick
    ## One flap then one tick produces vy=-4 and birdY=46.
    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    ## Test inclusive collision
    ## With addPipeAt(6,0,10) then one tick, pipe moves to x=5, birdY=51 and birdX=5 overlaps the pipe;
    ## Outside gap => gameOver==true; getBirdY()==51; getBirdX()==5.
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick(); // Pipe moves to x=5
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    ## Test scoring on trailing edge
    ## With addPipeAt(5,0,100), after two ticks the trailing edge equals birdX and score==1; isGameOver()==false; birdY progresses 50->51->53.
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        game.tick(); // Second tick
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
    }
}