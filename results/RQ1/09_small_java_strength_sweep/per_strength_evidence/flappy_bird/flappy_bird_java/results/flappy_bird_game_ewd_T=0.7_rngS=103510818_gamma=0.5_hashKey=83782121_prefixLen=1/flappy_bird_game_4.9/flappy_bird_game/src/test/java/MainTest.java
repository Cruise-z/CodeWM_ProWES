import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "BirdX should start at 5");
        assertEquals(50, game.getBirdY(), "BirdY should start at 50");
        assertEquals(0, game.getVy(), "Initial velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap(); // Sets vy to -5
        assertEquals(-5, game.getVy(), "After flap, vy should be -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After first tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After first tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe added at x=6 with gap from 0 to 10
        assertEquals(1, game.getPipeCount(), "One pipe should have been added to game");
        game.tick();
        assertTrue(game.isGameOver(), "After first tick, bird overlaps with pipe but birdY outside gap, so gameOver should be true");
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress from initial 50 to 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain at fixed value 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe added at x=5 with gap from 0 to 100 (should not collide)
        assertEquals(1, game.getPipeCount(), "One pipe should have been added to game");
        assertFalse(game.isGameOver(), "Initial gameOver state should remain false before any tick");
        assertEquals(5, game.getBirdX(), "BirdX should remain at fixed value 5");
        assertEquals(50, game.getBirdY(), "Initial Bird Y should not move in the first tick");
        assertEquals(0, game.getScore(), "Initial Score before any tick should remain 0");
        game.tick();
        assertEquals(51, game.getBirdY(), "After first tick, birdY should progress from initial 50 to 51");
        assertEquals(1, game.getScore(), "After first tick, bird crosses the pipe trailing edge, so the score should increase by 1");
        assertFalse(game.isGameOver(), "After first tick, bird inside the pipe gap, so gameOver state should remain false");
        assertEquals(5, game.getBirdX(), "BirdX should remain at fixed value 5");
        assertEquals(1, game.getPipeCount(), "One pipe is present in the game after one tick");
        assertEquals(5, game.pipes.get(0).x, "After first tick, pipe X-coordinate should have decreased by 1");
        assertEquals(true, game.pipes.get(0).scored, "After first tick, pipe scored state should change true");
        assertEquals(1, game.pipes.size(), "Number of pipes after one tick should remain 1");
        assertEquals(1, game.pipes.stream().filter(p -> p.scored).collect(Collectors.toList()).size(), "Number of scored pipes after one tick should remain 1");
    }
}