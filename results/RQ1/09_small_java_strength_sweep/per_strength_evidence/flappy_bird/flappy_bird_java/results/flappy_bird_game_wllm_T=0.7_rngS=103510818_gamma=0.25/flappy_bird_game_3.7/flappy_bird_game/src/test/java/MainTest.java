
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Initialize a new game before each test
        this.game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        Main.main(new String[]{});
        assertNotNull(game);
        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        // A02 = public Game()
        // A04 = public void flap()
        // A05 = public void tick()
        // A07 = public int getBirdY()
        // A08 = public int getVy()

        // Flap once and tick once
        game.flap();
        game.tick();

        // Verify the bird's y and vy after one flap and one tick
        assertEquals(-4, game.getVy()); // After flap vy=-5, after gravity vy=-4
        assertEquals(46, game.getBirdY()); // After bird movement birdY=46
    }

    @Test
    public void testCollisionInclusive() {
        // A02 = public Game()
        // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        // A05 = public void tick()
        // A10 = public boolean isGameOver()
        // A07 = public int getBirdY()
        // A06 = public int getBirdX()

        // Add pipe with x=6, safe gap [0,10]
        game.addPipeAt(6, 0, 10);

        // Move the pipe towards the bird and trigger collision
        game.tick(); // After tick: pipe.x=5, game.getBirdY()=51

        // Verify game over condition
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY()); // After gravity, bird moves to 51
        assertEquals(5, game.getBirdX()); // Bird x remains fixed at 5
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // A02 = public Game()
        // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        // A05 = public void tick()
        // A09 = public int getScore()
        // A10 = public boolean isGameOver()
        // A07 = public int getBirdY()

        // Add pipe with x=5, safe gap [0,100]
        game.addPipeAt(5, 0, 100);

        // Move the pipe towards the bird and trigger scoring
        game.tick(); // After first tick: pipe.x=4, game.getBirdY()=51
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());

        // After second tick: pipe.x=3, game.getBirdY()=53
        game.tick();
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());

        // Verify no additional scoring on subsequent ticks
        game.tick(); // After third tick: pipe.x=2, game.getBirdY()=56
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
    }
}