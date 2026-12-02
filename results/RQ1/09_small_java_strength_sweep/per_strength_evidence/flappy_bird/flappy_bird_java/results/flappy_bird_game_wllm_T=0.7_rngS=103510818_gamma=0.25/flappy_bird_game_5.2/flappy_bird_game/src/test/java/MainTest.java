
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

        // Verify collision occurs
        assertTrue(game.isGameOver(), "Bird did not collide with pipe with X=6, gap=[0,10] within the expected range after one tick.");
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-6), game.getBirdY(), "Bird Y-coordinate incorrect after colliding with pipe with X=6, gap=[0,10] within the expected range after one tick.");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after colliding with pipe with X=6, gap=[0,10] within the expected range after one tick.");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        // Setup a pipe that the bird will pass by the trailing edge
        game.addPipeAt(5, 0, 100);
        game.tick(); // Move the pipe towards and past the bird

        // Verify no scoring on first pass by the leading edge but score on pass by the trailing edge
        assertFalse(game.isGameOver(), "Bird collided when it should have passed through with X=5, gap=[0,100] within the expected range after first tick.");
        assertEquals(Main.Game.INITIAL_SCORE + 1, game.getScore(), "Bird was scored 0 points instead of 1 after pipe with X=5, gap=[0,100] within the expected range after first tick.");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after pipe with X=5, gap=[0,100] within the expected range after first tick.");

        // Check that the pipe can't be rescored upon additional movement past
        game.tick(); // No new points should be added
        assertFalse(game.isGameOver(), "Bird collided when it should have passed through with X=3, gap=[0,100] within the expected range after subsequent ticks.");
        assertEquals(Main.Game.INITIAL_SCORE + 1, game.getScore(), "Bird was scored 0 points instead of 1 after pipe with X=3, gap=[0,100] within the expected range after subsequent ticks.");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "Bird X-coordinate incorrect after pipe with X=3, gap=[0,100] within the expected range after subsequent ticks.");
    }
}