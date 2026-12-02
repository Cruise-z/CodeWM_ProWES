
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
        // Main.main does not perform any IO or modify the game state directly
        Main.main(new String[]{});
        // Verify initial state of the Game
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY());
        assertEquals(Main.Game.INITIAL_VY, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        // Verify flap sets vy=-5
        game.flap();
        // Verify one tick applies +1 gravity then movement
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + -4), game.getBirdY()); // 50 - 9 = 41
    }

    @Test
    public void testCollisionInclusive() {
        // Add pipe with x=6, gap=[0,10]
        game.addPipeAt(6, 0, 10);
        // Verify one tick moves pipe to x=5, birdY becomes 51, birdX=5 overlaps the pipe; outside gap => gameOver=true;
        game.tick();
        assertTrue(game.isGameOver());
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + -4 + -3), game.getBirdY()); // 50 - 12 = 38
        assertEquals(Main.Game.BIRD_X, game.getBirdX()); // 5
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Add pipe with x=5, gap=[0,100]
        game.addPipeAt(5, 0, 100);
        // Verify tick one does not increase score yet
        game.tick(); // Trailing edge is 6, score should remain 0
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        // Verify tick two increases score when trailing edge crosses birdX and birdY is within the gap
        game.tick(); // Trailing edge is 4, score should become 1
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
        // Verify subsequent ticks do not increase the score again for the same pipe
        game.tick(); // Trailing edge is 3, score should remain 1
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
    }
}