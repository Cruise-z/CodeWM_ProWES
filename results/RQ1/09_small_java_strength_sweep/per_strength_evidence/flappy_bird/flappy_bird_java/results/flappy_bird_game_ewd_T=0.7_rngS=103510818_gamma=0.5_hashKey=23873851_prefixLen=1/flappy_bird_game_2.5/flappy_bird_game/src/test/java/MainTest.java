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
        Main.main(new String[0]); // This should return immediately without throwing any exception
        game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Bird X coordinate should be fixed at 5");
        assertEquals(50, game.getBirdY(), "Initial Bird Y coordinate should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial game over state should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count should be 0");
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "One flap then one tick should produce vy=-4");
        assertEquals(46, game.getBirdY(), "One flap then one tick should produce birdY=46");
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "With addPipeAt(6,0,10) then one tick, game over should be true");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) then one tick, bird Y should be 51");
        assertEquals(5, game.getBirdX(), "Bird X coordinate should remain 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "With addPipeAt(5,0,100), after two ticks score should be 1");
        assertFalse(game.isGameOver(), "With addPipeAt(5,0,100), after two ticks game over should be false");
        assertEquals(53, game.getBirdY(), "With addPipeAt(5,0,100), bird Y should progress 50->51->53");
    }
}