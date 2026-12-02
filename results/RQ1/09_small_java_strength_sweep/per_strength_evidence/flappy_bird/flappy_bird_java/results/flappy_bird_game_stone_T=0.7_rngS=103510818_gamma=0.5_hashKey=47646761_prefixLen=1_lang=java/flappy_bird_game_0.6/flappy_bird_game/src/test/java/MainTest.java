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
        assertEquals(-4, game.getVy(), "After one flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, birdY should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With pipe at x=6, gap [0,10], one tick should result in gameOver=true");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "BirdX should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick: pipe's trailing edge is 6, birdX is 5, score should be 0
        assertEquals(0, game.getScore(), "After one tick, score should be 0");
        assertFalse(game.isGameOver(), "After one tick, gameOver should be false");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");

        game.tick(); // Second tick: pipe's trailing edge is 5, birdX is 5, score should be 1
        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertFalse(game.isGameOver(), "After two ticks, gameOver should be false");
        assertEquals(53, game.getBirdY(), "After two ticks, birdY should be 53");
    }
}