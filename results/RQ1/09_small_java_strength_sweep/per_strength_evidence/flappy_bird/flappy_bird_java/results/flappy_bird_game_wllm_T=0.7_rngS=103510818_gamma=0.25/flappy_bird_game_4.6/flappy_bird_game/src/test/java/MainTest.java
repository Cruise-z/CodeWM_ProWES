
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
        Main.main(null); // This should run without any issues and terminate immediately
        assertNotNull(this.game);
        assertEquals(Main.Game.BIRD_X, this.game.getBirdX()); // A06 = public int getBirdX()
        assertEquals(Main.Game.INITIAL_BIRD_Y, this.game.getBirdY()); // A07 = public int getBirdY()
        assertEquals(Main.Game.INITIAL_VY, this.game.getVy()); // A08 = public int getVy()
        assertEquals(0, this.game.getScore()); // A09 = public int getScore()
        assertFalse(this.game.isGameOver()); // A10 = public boolean isGameOver()
        assertEquals(0, this.game.getPipeCount()); // A12 = public int getPipeCount()
    }

    @Test
    public void testFlapPhysics() {
        // A02 = public Game()
        // A04 = public void flap()
        // A05 = public void tick()
        this.game.flap();
        this.game.tick(); // A05
        assertEquals(-4, this.game.getVy()); // A08
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-4), this.game.getBirdY()); // A07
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
        this.game.tick(); // A05
        assertTrue(this.game.isGameOver()); // A10
        assertEquals(Main.Game.INITIAL_BIRD_Y + Main.Game.GRAVITY, this.game.getBirdY()); // A07
        assertEquals(Main.Game.BIRD_X, this.game.getBirdX()); // A06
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
        this.game.tick(); // A05
        this.game.tick(); // A05
        assertEquals(1, this.game.getScore()); // A09
        assertFalse(this.game.isGameOver()); // A10
        assertEquals(Main.Game.INITIAL_BIRD_Y + (-5) + (-4), this.game.getBirdY()); // A07
    }
}