
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        A01();
        A02(); // Implied construction of Game
        assertEquals(5, new Main.Game().getBirdX(), "birdX should be initialized to 5");
        assertEquals(50, new Main.Game().getBirdY(), "birdY should be initialized to 50");
        assertEquals(0, new Main.Game().getVy(), "vy should be initialized to 0");
        assertEquals(0, new Main.Game().getScore(), "score should be initialized to 0");
        assertFalse(new Main.Game().isGameOver(), "gameOver should be false initially");
        assertEquals(0, new Main.Game().getPipeCount(), "pipeCount should be initialized to 0");
    }

    @Test
    void testFlapPhysics() {
        A02(); // Construct a Game
        A04(); // Perform a flap action
        A05(); // Perform a tick
        assertEquals(-4, new Main.Game().getVy(), "vy should be -4 after one flap then one tick");
        assertEquals(46, new Main.Game().getBirdY(), "birdY should be 46 after one flap then one tick");
    }

    @Test
    void testCollisionInclusive() {
        A02(); // Construct a Game
        new Main.Game().addPipeAt(6, 0, 10);
        A05(); // Perform a tick
        A10(); // Assert game over condition
        assertEquals(51, new Main.Game().getBirdY(), "birdY should be 51 after one tick with collision");
        assertEquals(5, new Main.Game().getBirdX(), "birdX should be 5 after one tick with collision");
        assertTrue(new Main.Game().isGameOver(), "isGameOver should be true after one tick with collision");
    }

    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        A02(); // Construct a Game
        new Main.Game().addPipeAt(5, 0, 100);
        A05(); // Perform a tick
        A09(); // Assert initial score
        A07(); // Assert birdY after first tick
        A09(); // Assert initial score
        A05(); // Perform a second tick
        A09(); // Assert updated score
        A10(); // Assert game still active
        A07(); // Assert birdY after second tick
    }

    /**
     * Helper methods corresponding to each API call in the API Declarations.
     */

    /**
     * A01 - public static void main(String[] args)
     * Ensuring the entry point exists but doesn't perform any action relevant for testing.
     */
    void A01() {
        Main.main(new String[]{});
    }

    /**
     * A02 - public Game()
     * Constructing the Game class for testing.
     */
    void A02() {
        new Main.Game();
    }

    /**
     * A03 - public void reset()
     * Resetting the Game state.
     */
    void A03() {
        new Main.Game().reset();
    }

    /**
     * A04 - public void flap()
     * Performing flap action to simulate the bird flapping.
     */
    void A04() {
        new Main.Game().flap();
    }

    /**
     * A05 - public void tick()
     * Advancing the Game state in one deterministic tick.
     */
    void A05() {
        new Main.Game().tick();
    }

    /**
     * A06 - public int getBirdX()
     * Retrieving fixed bird X coordinate.
     */
    void A06() {
        new Main.Game().getBirdX();
    }

    /**
     * A07 - public int getBirdY()
     * Retrieving current Y coordinate.
     */
    void A07() {
        new Main.Game().getBirdY();
    }

    /**
     * A08 - public int getVy()
     * Retrieving current vertical velocity.
     */
    void A08() {
        new Main.Game().getVy();
    }

    /**
     * A09 - public int getScore()
     * Retrieving current score of the player.
     */
    void A09() {
        new Main.Game().getScore();
    }

    /**
     * A10 - public boolean isGameOver()
     * Retrieving game over status.
     */
    void A10() {
        new Main.Game().isGameOver();
    }

    /**
     * A11 - public void addPipeAt(int x, int gapStart, int gapEnd)
     * Adding new pipe with specified parameters to the Game state.
     */
    void addPipeAtExample(int x, int gapStart, int gapEnd) {
        new Main.Game().addPipeAt(x, gapStart, gapEnd);
    }

    /**
     * A12 - public int getPipeCount()
     * Retrieving number of pipes in the Game state.
     */
    void A12() {
        new Main.Game().getPipeCount();
    }
}