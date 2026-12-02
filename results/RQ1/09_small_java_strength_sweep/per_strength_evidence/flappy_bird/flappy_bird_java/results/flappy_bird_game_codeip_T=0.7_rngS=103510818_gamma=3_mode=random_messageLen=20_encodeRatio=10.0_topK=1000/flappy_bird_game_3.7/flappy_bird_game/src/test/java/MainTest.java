// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // testMainReturnsAndInitialState
    // A01 = public static void main(String[] args)
    // A02 = public Game()
    // Expected: Main returns normally; a new Game reports birdX=5, birdY=50, vy=0, score=0, gameOver=false, and pipeCount=0.
    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();

        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "birdX should be 5");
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
        Main.Game game = new Main.Game();

        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "After one flap and one tick, vy should be -4");
        assertEquals(46, game.getBirdY(), "After one flap and one tick, birdY should be 46");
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
        Main.Game game = new Main.Game();

        game.addPipeAt(6, 0, 10);
        game.birdY = 51; // Simulate the bird being at y=51
        game.tick();

        assertTrue(game.isGameOver(), "After adding a pipe and moving the bird, gameOver should be true due to collision");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "birdX should remain 5");
        assertEquals(51, game.getBirdY(), "birdY should remain 51");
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
        Main.Game game = new Main.Game();

        game.addPipeAt(5, 0, 100);
        game.tick(); // Trailing edge is 6
        assertEquals(0, game.getScore(), "After one tick, score should remain 0");

        game.tick(); // Trailing edge is 5
        assertEquals(1, game.getScore(), "After two ticks, score should be 1");
        assertEquals(Main.Game.BIRD_X, game.getBirdX(), "birdX should remain 5");
        assertEquals(53, game.getBirdY(), "birdY should progress to 53");
        assertFalse(game.isGameOver(), "After two ticks, gameOver should remain false due to no collision");
    }
}