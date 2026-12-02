import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game over state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "One flap then one tick should produce vy=-4");
        assertEquals(46, game.getBirdY(), "One flap then one tick should produce birdY=46");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With addPipeAt(6,0,10) then one tick, should result in gameOver=true");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) then one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "With addPipeAt(6,0,10) then one tick, birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "With addPipeAt(5,0,100), after two ticks score should be 1");
        assertFalse(game.isGameOver(), "With addPipeAt(5,0,100), after two ticks gameOver should be false");
        assertEquals(53, game.getBirdY(), "With addPipeAt(5,0,100), after two ticks birdY should progress 50->51->53");
    }
}