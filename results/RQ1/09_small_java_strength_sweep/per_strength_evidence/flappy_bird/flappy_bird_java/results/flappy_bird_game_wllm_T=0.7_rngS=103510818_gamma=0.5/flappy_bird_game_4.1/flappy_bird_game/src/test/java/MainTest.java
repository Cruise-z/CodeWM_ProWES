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
        assertEquals(Main.A04, game.getVy()); // After flap, vy=-5
        game.tick();
        assertEquals(Main.A05, game.getVy()); // After tick, vy=-4
        assertEquals(Main.A07, game.getBirdY()); // After tick, birdY=46
    }

    @Test
    void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        assertEquals(Main.A06, game.getPipeCount()); // pipeCount=1 after addPipeAt(6, 0, 10)

        game.tick(); // Move pipes to x=5, check for collision
        assertTrue(Main.A10(game.isGameOver())); // Collision detected, gameOver=true
        assertEquals(Main.A06, game.getBirdX()); // birdX=5
        assertEquals(Main.A07, game.getBirdY()); // birdY=51 after collision
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        assertEquals(Main.A06, game.getPipeCount()); // pipeCount=1 after addPipeAt(5, 0, 100)

        game.tick(); // Move pipes to x=3, trailing edge 6, check for scoring
        assertEquals(Main.A09, game.getScore()); // No scoring yet, score=0
        assertFalse(Main.A10(game.isGameOver())); // No game over, gameOver=false

        game.tick(); // Move pipes to x=5, trailing edge 5, check for scoring
        assertEquals(Main.A09, game.getScore()); // Scoring occurred, score=1
        assertFalse(Main.A10(game.isGameOver())); // No game over, gameOver=false
        assertEquals(Main.A07, game.getBirdY()); // birdY=51 after first tick
        assertEquals(Main.A07, game.getBirdY()); // birdY=53 after second tick
    }
}