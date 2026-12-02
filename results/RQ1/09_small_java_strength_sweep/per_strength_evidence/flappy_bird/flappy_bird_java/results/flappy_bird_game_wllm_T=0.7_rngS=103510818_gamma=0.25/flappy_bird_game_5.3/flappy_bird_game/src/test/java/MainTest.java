
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        this.game = new Main.Game();
    }

    @Test
    void testMainReturnsAndInitialState() {
        // This test checks that the main method runs without exceptions
        Main.main(new String[]{});

        // Check the initial state of the Game
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY(), "Bird Y-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_VY, game.getVy(), "Bird vertical velocity incorrect after setup.");
        assertEquals(Main.Game.INITIAL_SCORE, game.getScore(), "Score incorrect after setup.");
        assertFalse(game.isGameOver(), "GameOver state is incorrect after setup.");
        assertEquals(0, game.getPipeCount(), "Pipe count incorrect after setup.");
    }

    @Test
    void testFlapPhysics() {
        // Check flap behavior
        game.flap();
        game.tick(); // Apply gravity and movement

        // Verify flap sets vy=-5, one tick yields vy=-4 and birdY=46
        assertEquals(-4, game.getVy(), "Bird vertical velocity incorrect after flap and one tick.");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-4), game.getBirdY(), "Bird Y-coordinate incorrect after flap and one tick.");
    }

    @Test
    void testCollisionInclusive() {
        // Setup a pipe that the bird will collide with
        game.addPipeAt(6, 0, 10);
        game.tick(); // Move the pipe towards and overlap with the bird

        // Verify game over state is true due to inclusive collision rule
        assertTrue(game.isGameOver(), "Bird-Y outside gap but collision didn't trigger game over.");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-4), game.getBirdY(), "Bird Y-coordinate incorrect after setup.");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        // Setup a pipe that the bird scores after its trailing edge has passed birdX=5
        game.addPipeAt(5, 0, 100);
        game.tick(); // After 1 tick: pipe trailing edge 6, scoring is expected in next step, so still score == 0
        assertFalse(game.isGameOver(), "Bird-Y outside gap but collision triggered unexpectedly game over.");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-4), game.getBirdY(), "Bird Y-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_SCORE + (-0), game.getScore(), "Bird hasn't crossed leading edge yet.");

        // After 2 tick: pipe trailing edge 4, scoring is expected in this tick
        // Check that the pipe trailing edge has scored exactly once
        game.tick();  
        assertFalse(game.isGameOver(), "Bird-Y outside gap but collision triggered unexpectedly game over.");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-4 + -5), game.getBirdY(), "Bird Y-coordinate incorrect after setup.");
        assertEquals(Main.Game.INITIAL_SCORE + (-0+1), game.getScore(), "Bird hasn't crossed leading edge yet.");
    }
}