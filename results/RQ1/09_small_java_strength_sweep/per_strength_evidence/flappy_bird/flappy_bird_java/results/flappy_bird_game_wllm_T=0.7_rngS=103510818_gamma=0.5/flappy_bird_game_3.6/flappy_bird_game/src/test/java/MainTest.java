
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class MainTest {
    
    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[] {});
        
        Main.Game game = new Main.Game();
        assertEquals(Main.Game.PIPE_WIDTH, 2, "Incorrect PIPE_WIDTH");
        assertEquals(Main.Game.SPEED, 1, "Incorrect SPEED");
        assertEquals(game.getBirdX(), 5, "Incorrect birdX");
        assertEquals(game.getBirdY(), 50, "Incorrect birdY");
        assertEquals(game.getVy(), 0, "Incorrect vy");
        assertEquals(game.getScore(), 0, "Incorrect score");
        assertFalse(game.isGameOver(), "Incorrect gameOver status");
        assertEquals(game.getPipeCount(), 0, "Incorrect pipe count");
    }
    
    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();
        assertEquals(game.getVy(), 0, "Initial vy is incorrect");

        game.flap();
        assertEquals(game.getVy(), -5, "After flap vy is incorrect");

        game.tick();
        assertEquals(game.getVy(), -4, "After tick Vy should be -4");
        assertEquals(game.getBirdY(), 46, "After tick birdY should be 46");
    }
    
    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        // Adding a pipe at x = 6, safe gap [0, 10]
        game.addPipeAt(6, 0, 10);
        assertEquals(game.getPipeCount(), 1, "Incorrect pipe count");
        
        // Move the pipe to x = 5, which should cause collision
        game.tick();
        assertTrue(game.isGameOver(), "Expected game over after collision");
        assertEquals(game.getBirdY(), 51, "Incorrect birdY after collision");
        assertEquals(game.getBirdX(), 5, "Incorrect birdX after collision");
    }
    
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        // Adding a pipe at x = 5, safe gap [0, 100]
        game.addPipeAt(5, 0, 100);
        assertEquals(game.getPipeCount(), 1, "Incorrect pipe count");
        
        // Move the pipe to x = 4
        game.tick();
        assertEquals(game.getPipeCount(), 1, "Incorrect pipe count");
        assertEquals(game.getBirdY(), 51, "Incorrect birdY after first tick");
        assertEquals(game.getScore(), 0, "Incorrect score after first tick");

        // Move the pipe to x = 3 and score should be 1 after this tick
        game.tick();
        assertEquals(game.getPipeCount(), 1, "Incorrect pipe count");
        assertEquals(game.getBirdY(), 53, "Incorrect birdY after second tick");
        assertEquals(game.getScore(), 1, "Incorrect score after second tick");
        assertFalse(game.isGameOver(), "Unexpected game over after scoring");
    }
}