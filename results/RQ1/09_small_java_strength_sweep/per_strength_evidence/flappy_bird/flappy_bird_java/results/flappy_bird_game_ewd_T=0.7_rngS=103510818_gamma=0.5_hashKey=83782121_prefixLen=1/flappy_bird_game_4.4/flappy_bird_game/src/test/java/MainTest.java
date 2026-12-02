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
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "birdY should be 50");
        assertEquals(0, game.getVy(), "vy should be 0");
        assertEquals(0, game.getScore(), "score should be 0");
        assertFalse(game.isGameOver(), "gameOver should be false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After first tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After first tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        assertEquals(1, game.getPipeCount(), "One pipe added, pipeCount should be 1");
        game.tick();
        assertTrue(game.isGameOver(), "bird overlaps with pipe outside gap, gameOver should be true");
        assertEquals(51, game.getBirdY(), "birdY should progress to 51");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        assertEquals(1, game.getPipeCount(), "One pipe added, pipeCount should be 1");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
        assertEquals(50, game.getBirdY(), "birdY should start at 50");
        assertEquals(0, game.getScore(), "score should start at 0");
        assertFalse(game.isGameOver(), "initial gameState should not be game over");

        game.tick();
        assertEquals(6, getTrailingEdgeOfFirstPipe(game.getPipes()), "pipe's trailing edge should now be x = 6");
        assertEquals(51, game.getBirdY(), "birdY should progress to 51");
        assertEquals(0, game.getScore(), "score should remain 0 after one tick");
        assertFalse(game.isGameOver(), "bird should not collide on gap");

        game.tick();
        assertEquals(5, getTrailingEdgeOfFirstPipe(game.getPipes()), "pipe's trailing edge should now be x = 5");
        assertEquals(52, game.getBirdY(), "birdY should progress to 52");
        assertEquals(1, game.getScore(), "score should increase to 1");
        assertFalse(game.isGameOver(), "bird should not collide on gap");

        game.tick();
        assertEquals(5, getTrailingEdgeOfFirstPipe(game.getPipes()), "pipe's trailing edge should remain x = 5");
        assertEquals(53, game.getBirdY(), "birdY should progress to 53");
        assertEquals(1, game.getScore(), "score should remain 1, pipe already scored");
        assertFalse(game.isGameOver(), "bird should not collide on gap");

        assertTrue(allPipesScored(game.getPipes()), "pipe should have been scored once");
    }

    private List<Main.Pipe> getPipes() {
        return game.pipes;
    }

    private boolean allPipesScored(List<Main.Pipe> pipes) {
        for (Main.Pipe pipe : pipes) {
            if (!pipe.scored) {
                return false;
            }
        }
        return true;
    }

    private int getTrailingEdgeOfFirstPipe(List<Main.Pipe> pipes) {
        if (pipes.isEmpty()) {
            throw new IllegalArgumentException("No pipes present");
        }
        return pipes.get(0).x + game.PIPE_WIDTH - 1;
    }
}