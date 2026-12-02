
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
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + -1 * Main.Game.GRAVITY), game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        // Setup pipe with gap [0, 10]
        game.addPipeAt(6, 0, 10);
        // Verify one tick moves the pipe and triggers a collision
        game.tick();
        // Check the bird overlaps the pipe and lies outside the gap
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.INITIAL_BIRD_Y + Main.Game.GRAVITY, game.getBirdY()); // 51
        assertTrue(game.isGameOver());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Setup pipe with large gap [0, 100]
        game.addPipeAt(5, 0, 100);
        // Verify tick one - pipe trailing edge is 6, score remains 0
        game.tick();
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        // Verify tick two - pipe trailing edge is 5, score becomes 1
        game.tick();
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        // Verify tick three - pipe trailing edge is 4, score stays 1 (pipe scored)
        game.tick();
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
    }
}