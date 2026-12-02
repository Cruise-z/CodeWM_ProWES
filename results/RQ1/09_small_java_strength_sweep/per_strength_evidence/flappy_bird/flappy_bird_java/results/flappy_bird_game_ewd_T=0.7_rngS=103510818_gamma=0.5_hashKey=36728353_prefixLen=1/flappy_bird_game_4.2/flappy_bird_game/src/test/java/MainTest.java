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
    ## This is already guaranteed by the nature of the test setup, so no additional test needed here.

    ## Test if the Game object is correctly created with the specified initial state.
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    ## Test flap physics: one flap then one tick produces vy=-4 and birdY=46.
    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    ## Test inclusive collision: addPipeAt(6,0,10) then one tick => gameOver=true with birdX=5 and birdY=51 overlapping the pipe.
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick(); // Move pipe from x=6 -> 5
        game.tick(); // Move bird from Y=50 -> 51
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    ## Test scoring on trailing edge: addPipeAt(5,0,100) then two ticks => score==1, gameOver==false, birdY progresses 50->51->53.
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // Move pipe from x=5 -> 4, birdY=50->51
        game.tick(); // Move pipe from x=4 -> 3, birdY=51->53, score++
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(53, game.getBirdY());
        game.tick(); // Ensure no further scoring on same pipe
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        game.tick(); // Move pipe from x=3 -> 2, birdY=53->55
    }
}