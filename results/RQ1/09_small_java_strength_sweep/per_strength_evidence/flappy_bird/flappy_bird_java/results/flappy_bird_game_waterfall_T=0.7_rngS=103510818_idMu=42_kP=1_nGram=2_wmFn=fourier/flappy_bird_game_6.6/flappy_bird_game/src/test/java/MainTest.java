import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertEquals(false, game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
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
        assertEquals(true, game.isGameOver(), "With addPipeAt(6,0,10) then one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) then one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "With addPipeAt(6,0,10) then one tick, birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(0, game.getScore(), "After one tick, score should remain 0");
        assertEquals(false, game.isGameOver(), "After one tick, gameOver should remain false");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");

        game.tick();
        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertEquals(false, game.isGameOver(), "After two ticks, gameOver should remain false");
        assertEquals(53, game.getBirdY(), "After two ticks, birdY should be 53");
    }
}