import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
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
        assertTrue(game.isGameOver(), "With addPipeAt(6,0,10) then one tick, gameOver should be true");
        assertEquals(51, game.getBirdY(), "With addPipeAt(6,0,10) then one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "With addPipeAt(6,0,10) then one tick, birdX should be 5");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        assertEquals(1, game.getScore(), "With addPipeAt(5,0,100), after two ticks the score should be 1");
        assertFalse(game.isGameOver(), "With addPipeAt(5,0,100), after two ticks, gameOver should be false");
        assertEquals(53, game.getBirdY(), "With addPipeAt(5,0,100), after two ticks, birdY should progress 50->51->53");
    }
}