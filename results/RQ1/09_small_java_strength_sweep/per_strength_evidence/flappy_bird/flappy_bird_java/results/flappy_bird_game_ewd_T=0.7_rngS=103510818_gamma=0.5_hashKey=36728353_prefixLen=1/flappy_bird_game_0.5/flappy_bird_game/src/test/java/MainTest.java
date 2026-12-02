import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[0]); // Main returns normally; a new Game reports birdX=5, birdY=50, vy=0, score=0, gameOver=false, and pipeCount=0.
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Immediately sets vy=-5 for the next tick processing.
        game.tick(); // Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy), pipe movement (each pipe x -= 1), collision (inclusive edges and gap bounds; if overlap and birdY outside gap then gameOver=true), then scoring (if not gameOver, increment score exactly when a pipe’s trailing edge equals birdX after movement; mark pipe scored).
        assertEquals(-4, game.getVy()); // One flap then one tick produces vy=-4
        assertEquals(46, game.getBirdY()); // and birdY=46.
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2; scored flag initialized to false.
        game.tick(); // One tick moves the pipe to x=5, birdY=51 and birdX=5 overlaps the pipe; outside gap => isGameOver()==true; getBirdY()==51; getBirdX()==5.
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2; scored flag initialized to false.
        game.tick(); // After one tick the pipe's trailing edge is 6 and score remains 0.
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        assertEquals(50, game.getBirdY());

        game.tick(); // After two ticks its left edge is 3 and trailing edge x=5, so score must be exactly 1 while gameOver remains false.
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
        assertEquals(53, game.getBirdY());
    }
}