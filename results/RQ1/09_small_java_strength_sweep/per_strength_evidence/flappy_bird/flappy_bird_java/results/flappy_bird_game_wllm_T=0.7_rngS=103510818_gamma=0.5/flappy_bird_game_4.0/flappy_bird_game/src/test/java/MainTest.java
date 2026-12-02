import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        Main.Game game = new Main.Game();
        assertEquals(Main.A06, game.getBirdX()); // birdX=5
        assertEquals(Main.A07, game.getBirdY()); // birdY=50
        assertEquals(Main.A08, game.getVy());   // vy=0
        assertEquals(Main.A09, game.getScore());// score=0
        assertFalse(Main.A10(game.isGameOver())); // gameOver=false
        assertEquals(Main.A12, game.getPipeCount());// pipeCount=0
    }

    @Test
    void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        assertEquals(Main.A04, game.getVy()); // vy=-5 after flap
        game.tick();                           // One tick
        assertEquals(Main.A05, game.getVy()); // vy=-4 after tick
        assertEquals(Main.A07, game.getBirdY()); // birdY=46 after tick
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        assertEquals(Main.A11, game.getPipeCount()); // pipeCount=1 after addPipeAt
        game.tick();                                  // One tick
        assertTrue(Main.A10(game.isGameOver()));       // bird overlaps pipe, outside gap => gameOver=true
        assertEquals(Main.A06, game.getBirdX());      // birdX=5
        assertEquals(Main.A07, game.getBirdY());      // birdY=51 after tick
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        assertEquals(Main.A11, game.getPipeCount()); // pipeCount=1 after addPipeAt
        game.tick();                                  // One tick
        assertEquals(Main.A09, game.getScore());      // score=0; trailing edge not crossed yet
        assertFalse(Main.A10(game.isGameOver()));       // bird not overlapping gap => gameOver=false
        assertEquals(Main.A07, game.getBirdY());      // birdY=51 after first tick
        game.tick();                                  // One more tick
        assertEquals(Main.A09, game.getScore());      // score=1; trailing edge crossed
        assertFalse(Main.A10(game.isGameOver()));       // bird not overlapping gap => gameOver=false
        assertEquals(Main.A07, game.getBirdY());      // birdY=53 after second tick
    }
}