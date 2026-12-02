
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
        // No IO or side effects expected from main method; just initialize a Game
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
        // Setup: Create a Game, add pipe with specified collision scenario, simulate one tick
        game.addPipeAt(6, 0, 10);
        game.tick();

        // Verify results
        assertTrue(game.isGameOver(), "Expect gameOver=true after pipe move and inclusive collision");
        assertEquals(51, game.getBirdY(), "Expect birdY=51 after pipe move and inclusive collision");
        assertEquals(5, game.getBirdX(), "Expect fixed birdX=5 in this scenario");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // Setup: Create a Game, add pipe with specified scoring scenario, simulate two ticks
        game.addPipeAt(5, 0, 100);
        game.tick();  // After first tick: pipe trailing edge becomes x=3, trailing edge 6, score should remain 0
        game.tick();  // After second tick: pipe trailing edge becomes x=5, trailing edge 4, score should become 1

        // Verify results
        assertFalse(game.isGameOver(), "Expect gameOver=false as the bird is safely in the pipe gap");
        assertEquals(2, game.getBirdY(), "Expect birdY=53 after two ticks");
        assertEquals(1, game.getScore(), "Expect score=1 after pipe trailing edge crosses the bird");
    }
}