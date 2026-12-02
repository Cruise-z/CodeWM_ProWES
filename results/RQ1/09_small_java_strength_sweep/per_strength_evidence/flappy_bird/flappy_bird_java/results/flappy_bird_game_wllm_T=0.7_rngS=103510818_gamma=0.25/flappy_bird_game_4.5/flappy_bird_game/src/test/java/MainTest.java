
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
        Main.main(null); // This should run without any issues and return immediately
        assertEquals(Main.Game.BIRD_X, game.getBirdX()); // A06 = public int getBirdX()
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY()); // A07 = public int getBirdY()
        assertEquals(Main.Game.INITIAL_VY, game.getVy()); // A08 = public int getVy()
        assertEquals(0, game.getScore()); // A09 = public int getScore()
        assertFalse(game.isGameOver()); // A10 = public boolean isGameOver()
        assertEquals(0, game.getPipeCount()); // A12 = public int getPipeCount()
    }

    @Test
    public void testFlapPhysics() {
        // A02 = public Game()
        // A04 = public void flap()
        // A05 = public void tick()
        // A07 = public int getBirdY()
        // A08 = public int getVy()
        this.game.flap();
        this.game.tick(); // After one flap and one tick: vy=-4 and birdY=46
        assertEquals(-4, this.game.getVy()); // A08
        assertEquals(46, this.game.getBirdY()); // A07
    }

    @Test
    public void testCollisionInclusive() {
        // A02 = public Game()
        // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        // A05 = public void tick()
        // A10 = public boolean isGameOver()
        // A07 = public int getBirdY()
        // A06 = public int getBirdX()
        this.game.addPipeAt(6, 0, 10);
        this.game.tick(); // After adding a pipe and one tick: pipe moves to x=5, bird overlaps the pipe outside the gap
        assertTrue(this.game.isGameOver()); // A10
        assertEquals(5, this.game.getBirdX()); // A06
        assertEquals(51, this.game.getBirdY()); // A07
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // A02 = public Game()
        // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        // A05 = public void tick()
        // A09 = public int getScore()
        // A10 = public boolean isGameOver()
        // A07 = public int getBirdY()
        this.game.addPipeAt(5, 0, 100);
        this.game.tick(); // After two ticks: pipe trailing edge crosses the bird and score should be 1
        this.game.tick(); // Additional tick to ensure score stays correct
        assertFalse(this.game.isGameOver()); // A10
        assertEquals(2, this.game.getBirdY()); // A07
        assertEquals(1, this.game.getScore()); // A09
    }
}