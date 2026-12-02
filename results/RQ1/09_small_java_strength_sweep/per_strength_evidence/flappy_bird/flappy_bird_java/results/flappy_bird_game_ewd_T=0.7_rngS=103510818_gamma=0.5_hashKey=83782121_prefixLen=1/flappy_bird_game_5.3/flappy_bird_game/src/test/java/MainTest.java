import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    testFlapPhysics() {
        game.flap();
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After flap followed by tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap followed by tick, birdY should be 46");
    }

    @Test
    testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");
        game.tick();
        assertTrue(game.isGameOver(), "After adding a pipe at x=6 with gap 0-10 and ticking once, gameOver should be true");
        assertEquals(51, game.getBirdY(), "After adding a pipe at x=6 with gap 0-10 and ticking once, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "After adding a pipe, pipe count should be 1");
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(5, game.getPipeAt(5).x, "Initial pipeX should be 5");
        assertEquals(5, game.getPipeAt(5).gapStart, "Initial pipe gapStart should be 0");
        assertEquals(100, game.getPipeAt(5).gapEnd, "Initial pipe gapEnd should be 100");

        game.tick();
        assertEquals(5, game.getScore(), "After first tick, birdX is still within pipeX+width and score should not increase");
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress from 50 to 51");
        assertEquals(3, game.getPipeAt(5).x, "After first tick, pipeX should progress from 5 to 3");

        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
        assertEquals(3, game.getPipeAt(5).x, "After first tick, pipeX should progress from 5 to 3");

        assertFalse(game.getPipeAt(5).scored, "After first tick, pipe scored should remain false");
        assertFalse(game.isGameOver(), "After first tick, gameOver should remain false due to bird inside safe vertical range");

        game.tick();
        assertEquals(1, game.getScore(), "After second tick, birdX is now past pipeX+width and score should increase to 1");
        assertEquals(53, game.getBirdY(), "After second tick, birdY should progress from 51 to 53");

        assertTrue(game.getPipeAt(5).scored, "After second tick, pipe scored should now be true");
        assertFalse(game.isGameOver(), "After second tick, gameOver should remain false due to bird inside safe vertical range");
    }
}