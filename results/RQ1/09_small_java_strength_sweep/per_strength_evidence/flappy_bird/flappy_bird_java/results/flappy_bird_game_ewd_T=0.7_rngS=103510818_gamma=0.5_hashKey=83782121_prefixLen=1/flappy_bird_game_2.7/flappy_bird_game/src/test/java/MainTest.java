import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[0]);  // Call main to ensure it runs without exceptions

        assertEquals(5, game.getBirdX());
        assertEquals(50, game.getBirdY());
        assertEquals(0, game.getVy());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(0, game.getPipeCount());
    }

    @Test
    public void testFlapPhysics() {
        game.flap();  // Apply a flap action
        game.tick();  // Process the tick after flap

        assertEquals(-4, game.getVy());
        assertEquals(46, game.getBirdY());
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);  // Add a pipe that will collide with the bird
        game.tick();  // Process the tick which will cause the collision

        assertTrue(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(5, game.getBirdX());
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);  // Add a pipe that will allow the bird to score
        game.tick();  // First tick moves the pipe's trailing edge to 5, scoring occurs
        game.tick();  // Second tick moves the bird further

        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(51, game.getBirdY());
        assertEquals(53, game.getBirdY());
    }
}