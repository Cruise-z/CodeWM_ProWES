
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class MainTest {
    
    @Test
    public void testMainReturnsAndInitialState() {
        Main.Game game = new Main.Game();
        assertEquals(Main.A06, game.getBirdX(), "BirdX should be 5");
        assertEquals(Main.A07, game.getBirdY(), "BirdY should be 50");
        assertEquals(Main.A08, game.getVy(), "Vy should be 0");
        assertEquals(Main.A09, game.getScore(), "Score should be 0");
        assertFalse(Main.A10, game.isGameOver(), "GameOver should be false");
        assertEquals(Main.A12, game.getPipeCount(), "Pipe count should be 0");
    }
    
    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        game.flap();
        assertEquals(Main.A04, -5, game.getVy(), "Vy should be -5 after flap");
        game.tick();
        assertEquals(Main.A04, -4, game.getVy(), "Vy should be -4 after first tick");
        assertEquals(Main.A07, 46, game.getBirdY(), "BirdY should be 46 after first tick");
    }
    
    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(Main.A10, game.isGameOver(), "GameOver should be true after collision");
        assertEquals(Main.A07, 51, game.getBirdY(), "BirdY should be 51 after collision");
        assertEquals(Main.A06, 5, game.getBirdX(), "BirdX should be 5 after collision");
    }
    
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick(); // Pipe x = 4
        assertEquals(Main.A09, 0, game.getScore(), "Score should be 0 after first tick");
        assertFalse(Main.A10, game.isGameOver(), "GameOver should be false after first tick");
        assertEquals(Main.A07, 51, game.getBirdY(), "BirdY should be 51 after first tick");

        game.tick(); // Pipe x = 3, trailing edge = 5
        assertEquals(Main.A09, 1, game.getScore(), "Score should be 1 after second tick");
        assertFalse(Main.A10, game.isGameOver(), "GameOver should be false after second tick");
        assertEquals(Main.A07, 53, game.getBirdY(), "BirdY should be 53 after second tick");

        game.tick(); // Pipe x = 2, trailing edge = 4
        assertEquals(Main.A09, 1, game.getScore(), "Score should remain 1 after subsequent ticks");
    }
}