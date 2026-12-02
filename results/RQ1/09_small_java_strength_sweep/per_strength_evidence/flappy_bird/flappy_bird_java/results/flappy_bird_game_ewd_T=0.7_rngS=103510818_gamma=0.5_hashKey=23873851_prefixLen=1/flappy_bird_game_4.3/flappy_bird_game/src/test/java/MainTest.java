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
    public void testMainReturnsAndInitialState() {
        Main.main(new String[0]); // This should return immediately without throwing exceptions
        game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial bird X position should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y position should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game state should not be game over");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flop();
        game.tick();
        assertEquals(-4, game.getVy(), "One flap then one tick produces vy=-4");
        assertEquals(46, game.getBirdY(), "One flap then one tick produces birdY=46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With addPipeAt(6,0,10) then one tick, game should be over");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) then one tick, bird Y should be 51");
        assertEquals(5, game.getBirdX(), "Bird X position should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "With addPipeAt(5,0,100) then two ticks score should be 1");
        assertFalse(game.isGameOver(), "With addPipeAt(5,0,100) then two ticks game should not be over");
        assertEquals(53, game.getBirdY(), "With addPipeAt(5,0,100) then two ticks bird Y should progress to 53");
    }
}