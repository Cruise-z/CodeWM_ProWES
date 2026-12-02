
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new game before each test
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        // No IO or side effects expected in Main.main; just initialize a Game
        Main.main(new String[]{});
    }

    @Test
    public void testFlapPhysics() {
        // Setup: Create a Game, simulate a flap followed by a tick
        game.flap();
        game.tick();

        // Verify results
        assertEquals(-4, game.getVy(), "Expect vy=-4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Expect birdY=46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        // Setup: Create a Game, add pipe with specified edges, simulate one tick
        game.addPipeAt(6, 0, 10);
        game.tick();

        // Verify results
        assertTrue(game.isGameOver(), "Expect gameOver=true after pipe move and overlap outside gap");
        assertEquals(51, game.getBirdY(), "Expect birdY=51 after pipe move and overlap outside gap");
        assertEquals(5, game.getBirdX(), "Expect fixed birdX=5, unchanged");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Setup: Create a Game, add pipe with specified edges, simulate two ticks
        game.addPipeAt(5, 0, 100);
        game.tick(); // After this tick: pipe trailing edge at x=4, score should remain 0
        game.tick(); // After this tick: pipe trailing edge at x=3, trailing edge == birdX=5, score should be 1

        // Verify results
        assertFalse(game.isGameOver(), "Expect gameOver=false as bird is within the gap on both ticks");
        assertEquals(2, game.getBirdY(), "Expect birdY=53 after two ticks");
        assertEquals(1, game.getScore(), "Expect score=1 after pipe trailing edge crosses the bird");
    }
}