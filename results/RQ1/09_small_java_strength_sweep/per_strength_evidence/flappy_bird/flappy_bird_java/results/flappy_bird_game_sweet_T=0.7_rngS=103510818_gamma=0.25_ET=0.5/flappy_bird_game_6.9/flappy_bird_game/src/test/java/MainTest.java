import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should be 5");
        assertEquals(50, game.getBirdY(), "Initial bird Y-coordinate should be 50");
        assertEquals(0, game.getVy(), "Initial vertical velocity should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Game should not be over initially");
        assertEquals(0, game.getPipeCount(), "No pipes should be added initially");
    }

    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "Bird vy should be -4 after one flap and one tick");
        assertEquals(46, game.getBirdY(), "Bird Y-position should be 46 after one flap and one tick");
    }

    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "Game should be over when bird collides with pipe");
        assertEquals(51, game.getBirdY(), "Bird Y-position should be 51 after colliding with pipe");
        assertEquals(5, game.getBirdX(), "Bird X-coordinate should remain 5, within the pipe range");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick(); // After 1st tick: pipe trailing edge == 6, score should remain 0
        assertFalse(game.isGameOver(), "Game should not be over when鳥 hasnt collided but pipe trailing edge hasnt pasted bird");
        assertEquals(0, game.getScore(), "Score should remain 0 after first tick due to traili ng edge hasnt pasted bird");
        assertEquals(51, game.getBirdY(), "Bird Y-position should be 51 after first tick due to gravitational pull");
        game.tick(); // After 2nd tick: pipe trailing edge == 5, score should remain 1 as passed bird once
        assertFalse(game.isGameOver(), "Game should not be over when鳥 hasnt collided but pipe trailing edge has already pas ted bird");
        assertEquals(1, game.getScore(), "Score should progress one point upon trailing edge equal bird");
        assertEquals(53, game.getBirdY(), "Bird Y-position should progress +1 to 53");
    }
}