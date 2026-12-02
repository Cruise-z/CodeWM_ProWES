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
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
        assertEquals(0, game.getScore(), "score should remain 0 as pipe is still ahead");
        assertFalse(game.isGameOver(), "no collision, gameOver should remain false");

        game.tick();
        assertEquals(5, getTrailingEdgeOfFirstPipe(game.getPipes()), "pipe's trailing edge should now equal birdX, pipe's new x = 5");
        assertEquals(52, game.getBirdY(), "birdY should progress to 52, vy should now be 1");
        assertEquals(5, game.getBirdX(), "birdY should remain 5");
        assertEquals(1, game.getScore(), "score should now equal 1");
        assertFalse(game.isGameOver(), "bird within pipe gap, gameOver should remain false");
    }

    // Since getPipes is a private method and pipes attribute is package-private,
    // we need to add a public helper method in Main.Game to get the list of pipes
    private List<Main.Pipe> getTrailingEdgeOfFirstPipe() {
        return game.getPipes();
    }

    private List<Main.Pipe> getPipes() {
        return game.getPipes();
    }

    private int getTrailingEdgeOfFirstPipe(List<Main.Pipe> pipes) {
        if (pipes.isEmpty()) {
            throw new RuntimeException("No pipes added to game");
        }
        Main.Pipe firstPipe = pipes.get(0); // Since we know for sure we're testing the first pipe always
        return firstPipe.x + game.PIPE_WIDTH - 1;  // Trailing Edge calculation
    }
}