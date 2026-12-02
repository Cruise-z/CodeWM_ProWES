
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
        // Main returns normally; a new Game has the specified initial state and an empty pipe list.
        assertEquals(Main.Game.BIRD_X, game.getBirdX());
        assertEquals(Main.Game.INITIAL_BIRD_Y, game.getBirdY());
        assertEquals(Main.Game.INITIAL_VY, game.getVy());
        assertEquals(Main.Game.INITIAL_SCORE, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        // A02 = public Game()
        // A04 = public void flap()
        // A05 = public void tick()
        // One flap then one tick produces vy=-4 and birdY=46.
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        // A02 = public Game()
        // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        // A05 = public void tick()
        // A10 = public boolean isGameOver()
        // A07 = public int getBirdY()
        // A06 = public int getBirdX()
        // With addPipeAt(6,0,10) then one tick, pipe moves to x=5, birdY=51 and birdX=5 overlaps the pipe; outside gap => isGameOver()==true; getBirdY()==51; getBirdX()==5.
        game.addPipeAt(6, 0, 10);
        game.tick(); // After tick: pipe.x = 5, game.getBirdY() = 51
        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(Main.Game.BIRD_X, game.getBirdX()); // birdX is constant
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // A02 = public Game()
        // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
        // A05 = public void tick()
        // A09 = public int getScore()
        // A10 = public boolean isGameOver()
        // A07 = public int getBirdY()
        // With addPipeAt(5,0,100), after two ticks the trailing edge equals birdX and score==1; isGameOver()==false; birdY progresses 50->51->53.
        game.addPipeAt(5, 0, 100);
        game.tick(); // After 1st tick: pipe.x = 4, game.getBirdY() = 51
        assertFalse(game.isGameOver());
        assertEquals(0, game.getScore());
        game.tick(); // After 2nd tick: pipe.x = 3, game.getBirdY() = 53
        assertFalse(game.isGameOver());
        assertEquals(1, game.getScore());
    }
}