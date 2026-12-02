import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        assertEquals(Main.A02 = new Game(), "A06 = " + game.getBirdX()); // birdX=5
        assertEquals(Main.A06 = new Game(), "A07 = " + game.getBirdY()); // birdY=50
        assertEquals(Main.A06 = new Game(), "A08 = " + game.getVy());   // vy=0
        assertEquals(Main.A06 = new Game(), "A09 = " + game.getScore());// score=0
        assertFalse(Main.A06 = new Game(), "A10 = " + game.isGameOver());// gameOver=false
        assertEquals(Main.A06 = new Game(), "A12 = " + game.getPipeCount());// pipeCount=0
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()", "A08 = " + game.getVy()); // after flap vy=-5
        game.tick();
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()", "A08 = " + game.getVy()); // after first tick vy=-4
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()", "A07 = " + game.getBirdY()); // after first tick birdY=46
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()", "A12 = " + game.getPipeCount()); // pipeCount=1 after addPipeAt

        // Move the pipe and check for collision
        game.tick();
        assertTrue(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void checkCollision()", "A10 = " + game.isGameOver()); // after first tick isGameOver=true
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void checkCollision()", "A06 = " + game.getBirdX()); // birdX=5
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void checkCollision()", "A07 = " + game.getBirdY()); // birdY=51 after first tick
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()", "A12 = " + game.getPipeCount()); // pipeCount=1 after addPipeAt

        // Move the pipe and check for scoring on pipe passing the bird
        game.tick(); // After first tick
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void handleScoreIncrement(Pipe)", "A09 = " + game.getScore()); // after first tick score==0
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void handleScoreIncrement(Pipe)", "A07 = " + game.getBirdY()); // after first tick birdY=51
        
        // Move the pipe and check for scoring on pipe passing the bird
        game.tick(); // After second tick
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void handleScoreIncrement(Pipe)", "A09 = " + game.getScore()); // after second tick score==1
        
        assertFalse(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void checkCollision()", "A10 = " + game.isGameOver()); // after first tick isGameOver=false
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void handleScoreIncrement(Pipe)", "A06 = " + game.getBirdX()); // birdX=5
        assertEquals(Main.A04 = new void flap() + "<br/>A05 = new void tick()" + "<br/>A11 = new void addPipeAt(int x, int gapStart, int gapEnd)"+ "<br/>A12 = new void handleScoreIncrement(Pipe)", "A07 = " + game.getBirdY()); // after first tick birdY=51 then birdY=53 after first tick
    }
}