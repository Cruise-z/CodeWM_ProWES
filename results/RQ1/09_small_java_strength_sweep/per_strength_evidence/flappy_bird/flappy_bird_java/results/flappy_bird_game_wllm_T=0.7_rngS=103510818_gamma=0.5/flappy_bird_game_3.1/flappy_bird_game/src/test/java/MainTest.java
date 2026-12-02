
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{}); // Ensure it runs without exceptions or side effects
        Main.Game game = new Main.Game();

        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "After flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "After adding a pipe at (6, 0, 10) and one tick, game should be over");
        assertEquals(51, game.getBirdY(), "After adding a pipe at (6, 0, 10) and one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick(); // After first tick, trailing edge is 6, score should be 0
        game.tick(); // After second tick, trailing edge is 5, score should be 1

        assertEquals(1, game.getScore(), "After adding a pipe at (5, 0, 100) and two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After adding a pipe at (5, 0, 100) and two ticks, game should not be over");
        assertEquals(51, game.getBirdY(), "After adding a pipe at (5, 0, 100) and first tick, birdY should be 51");
        assertEquals(53, game.getBirdY(), "After adding a pipe at (5, 0, 100) and second tick, birdY should be 53");
    }
}