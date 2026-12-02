import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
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
        assertTrue(game.isGameOver(), "Bird should collide with pipe and game should be over");
        assertEquals(51, game.getBirdY(), "After tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertFalse(game.isGameOver(), "Bird should not collide with pipe");
        assertEquals(0, game.getScore(), "Score should remain 0 after first tick");
        game.tick();
        assertFalse(game.isGameOver(), "Bird should not collide with pipe");
        assertEquals(1, game.getScore(), "Score should be 1 after second tick");
        assertEquals(53, game.getBirdY(), "BirdY should progress to 53");
    }
}