import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    // testMainReturnsAndInitialState
    // A01 = public static void main(String[] args)
    // A02 = public Game()
    // Expected: Main returns normally; a new Game has the specified initial state and an empty pipe list.
    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "birdX should be 5");
        assertEquals(50, game.getBirdY(), "birdY should be 50");
        assertEquals(0, game.getVy(), "vy should be 0");
        assertEquals(0, game.getScore(), "score should be 0");
        assertFalse(game.isGameOver(), "gameOver should be false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be 0");
    }

    // testFlapPhysics
    // A02 = public Game()
    // A04 = public void flap()
    // A05 = public void tick()
    // Expected: One flap then one tick produces vy=-4 and birdY=46.
    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "vy should be -4");
        assertEquals(46, game.getBirdY(), "birdY should be 46");
    }

    // testCollisionInclusive
    // A02 = public Game()
    // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
    // A05 = public void tick()
    // A10 = public boolean isGameOver()
    // A07 = public int getBirdY()
    // A06 = public int getBirdX()
    // Expected: With addPipeAt(6,0,10) then one tick, pipe moves to x=5, birdY=51 and birdX=5 overlaps the pipe; outside gap => isGameOver()==true; getBirdY()==51; getBirdX()==5.
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "isGameOver should be true after collision");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after collision");
        assertEquals(5, game.getBirdX(), "birdX should remain 5");
    }

    // testScoreAfterTrailingEdgeCrosses
    // A02 = public Game()
    // A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
    // A05 = public void tick()
    // A09 = public int getScore()
    // A10 = public boolean isGameOver()
    // A07 = public int getBirdY()
    // Expected: With addPipeAt(5,0,100), after two ticks the trailing edge equals birdX and score==1; isGameOver()==false; birdY progresses 50->51->53.
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        assertEquals(0, game.getScore(), "Score should remain 0 after first tick");
        assertEquals(false, game.isGameOver(), "isGameOver should remain false after first tick");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after first tick");

        game.tick(); // Second tick
        assertEquals(1, game.getScore(), "Score should be incremented to 1 after second tick");
        assertEquals(false, game.isGameOver(), "isGameOver should remain false after second tick");
        assertEquals(53, game.getBirdY(), "birdY should be 53 after second tick");
    }
}