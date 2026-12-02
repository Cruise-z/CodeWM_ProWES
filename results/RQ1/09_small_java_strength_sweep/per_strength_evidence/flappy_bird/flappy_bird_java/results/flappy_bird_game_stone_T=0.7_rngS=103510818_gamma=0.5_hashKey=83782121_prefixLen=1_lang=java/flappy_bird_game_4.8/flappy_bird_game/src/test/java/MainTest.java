import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        assertEquals(-5, game.getVy(), "Flap sets vy to -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After one tick, vy should increase by 1 to -4");
        assertEquals(46, game.getBirdY(), "After one tick, birdY should increase by current vy to 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe moves to 5 on next tick
        assertEquals(1, game.getPipeCount(), "One pipe is added to game");
        game.tick();
        assertTrue(game.isGameOver(), "Bird collides with pipe and gameOver should be true");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51");
        assertEquals(5, game.getBirdX(), "Bird X remains 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe moves to 5 on next tick
        assertEquals(1, game.getPipeCount(), "One pipe is added to game");
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge should be at 5");
        assertEquals(1, game.pipes.get(0).gapStart, "Pipe gap start should remain 0 after tick");
        assertEquals(1, game.pipes.get(0).gapEnd, "Pipe gap end should remain 100 after tick");
        assertEquals(51, game.getBirdY(), "Bird Y should progress from 50 to 51");
        assertEquals(5, game.getBirdX(), "Bird X remains 5");
        assertEquals(0, game.getScore(), "Bird has not yet scored as pipe is just ahead");
        assertFalse(game.getGameOver(), "Game should not be over");

        game.tick();
        assertEquals(3, game.pipes.get(0).x, "After second tick, pipe's left edge should be at 5");
        assertEquals(1, game.pipes.get(0).gapStart, "Pipe gap start should remain 0 after tick");
        assertEquals(1, game.pipes.get(0).gapEnd, "Pipe gap end should remain 100 after tick");
        assertEquals(51, game.pipes.get(0).gapStart, "Pipe gap start should remain 0 after tick");
        assertEquals(1, game.pipes.get(0).gapEnd, "Pipe gap end should remain 100 after tick");
        assertEquals(52, game.getBirdY(), "Bird Y should progress from 51 to 52");
        assertEquals(5, game.getBirdX(), "Bird X remains 5");
        assertEquals(1, game.getScore(), "Bird scores 1 point for pipe crossing");
        assertFalse(game.getGameOver(), "Game should not be over");
    }
}