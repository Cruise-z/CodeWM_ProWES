
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainReturnsAndInitialState() {
        A01 = public static void main(String[] args); 
        A02 = public Game();
        Main main = new Main();
        Main.Game game = new Main.Game();
        
        assertEquals(5, game.getBirdX(), "birdX should be initialized to 5");
        assertEquals(50, game.getBirdY(), "birdY should be initialized to 50");
        assertEquals(0, game.getVy(), "vy should be initialized to 0");
        assertEquals(0, game.getScore(), "score should be initialized to 0");
        assertFalse(game.isGameOver(), "gameOver should be initialized to false");
        assertEquals(0, game.getPipeCount(), "pipeCount should be initialized to 0");
    }
    
    @Test
    void testFlapPhysics() {
        A02 = public Game();
        A04 = public void flap();
        A05 = public void tick();
        A07 = public int getBirdY();
        A08 = public int getVy();
        
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        
        assertEquals(-4, game.getVy(), "After one flap then one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap then one tick, birdY should be 46");
    }
    
    @Test
    void testCollisionInclusive() {
        A02 = public Game();
        A11 = public void addPipeAt(int x, int gapStart, int gapEnd);
        A05 = public void tick();
        A10 = public boolean isGameOver();
        A07 = public int getBirdY();
        A06 = public int getBirdX();
        
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        
        assertTrue(game.isGameOver(), "After one tick with the pipe at (x=6, gap=[0, 10]), a collision should have occurred");
        assertEquals(51, game.getBirdY(), "After one tick, birdY should be 51");
        assertEquals(5, game.getBirdX(), "birdX should be initialized to and stay at 5");
    }
    
    @Test
    void testScoreAfterTrailingEdgeCrosses() {
        A02 = public Game();
        A11 = public void addPipeAt(int x, int gapStart, int gapEnd);
        A05 = public void tick();
        A09 = public int getScore();
        A10 = public boolean isGameOver();
        A07 = public int getBirdY();
        
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        assertEquals(0, game.getScore(), "After one tick, score should be 0");
        game.tick(); // Second tick
        assertEquals(1, game.getScore(), "After two ticks, score should be exactly 1");
        assertFalse(game.isGameOver(), "After two ticks, gameOver should be false");
        assertEquals(53, game.getBirdY(), "After second tick, birdY should progress to 53");
    }
}