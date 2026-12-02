
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new game instance before each test
        this.game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        // This test checks that Main.main runs without exceptions
        // No assertions needed as the main method just constructs a Game
        Main.main(new String[0]);

        // Verify initial state of the Game
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY(), "Bird Y-coordinate should be 50");
        assertEquals(Main.Game.INITIAL_VY, game.getVy(), "Bird vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "There should be 0 pipes initially");
    }

    @Test
    public void testFlapPhysics() {
        // Verify flap sets the bird's vy correctly
        game.flap();
        assertEquals(-5, game.getVy(), "Bird vy should be -5 after flap");

        // Verify one tick processes the vy correctly
        game.tick();
        assertEquals(-4, game.getVy(), "Bird vy should be -4 after one tick");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + (-4)) / 2, game.getBirdY(), "Bird Y should progress accordingly");
    }

    @Test
    public void testCollisionInclusive() {
        // Setup a pipe that the bird will collide with on the next tick
        game.addPipeAt(6, 0, 10);

        // Verify initial state before ticking
        assertFalse(game.isGameOver(), "Game should not be over before collision");

        // Advance game by a tick causing collision
        game.tick();

        // Verify game over state and bird position
        assertTrue(game.isGameOver(), "Game should be over after colliding");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate should remain 5");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + (-4)) / 2, game.getBirdY(), "Bird Y-coordinate should progress accordingly");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Setup a pipe that the bird will pass on the second tick
        game.addPipeAt(5, 0, 100);

        // Advance game by the first tick
        game.tick();
        // Verify no scoring on first pass-through the pipe
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(0, game.getScore(), "Score should remain 0");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate should remain 5");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + (-4)) / 2, game.getBirdY(), "Bird Y-coordinate should progress accordingly");
        // Verify one pipe present
        assertEquals(1, game.getPipeCount(), "There should be 1 pipe");

        // Advance game by the second tick causing scoring
        game.tick();
        // Verify game not over, scoring incremented, and bird progression
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(1, game.getScore(), "Score should be 1 after pipe trailing edge crosses");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate should remain 5");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5 + (-4)) / 2 * 2, game.getBirdY(), "Bird Y-coordinate should progress accordingly");
        // Verify no additional scoring on repeated ticks
        game.tick();
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(1, game.getScore(), "Score should remain 1 after subsequent ticks");
        // Verify no additional pipes
        assertEquals(1, game.getPipeCount(), "There should remain 1 pipe");
    }
}