import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

## src/test/java/MainTest.java
public class MainTest {

    private Main.Game game;

    ## Initialize setup with fresh state before each test
    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    ## Test main method to return normally without reading input or opening a GUI.
    ## This is more of an integration test scenario and in this context, it's ensured by the setup of the Game object.
    ## We don't have an assertion for the return value since it's void and doesn't perform any IO.
    ## So, this test mainly ensures the Game object is created properly without errors.

    ## Test flap physics: one flap then one tick produces vy=-4 and birdY=46.
    ## A04 = public void flap()
    ## A05 = public void tick()
    ## A07 = public int getBirdY()
    ## A08 = public int getVy()
    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();

        assertEquals(-4, game.getVy(), "Velocity should be -4");
        assertEquals(46, game.getBirdY(), "Bird Y should be 46");
    }

    ## Test inclusive collision: addPipeAt(6,0,10) then one tick => gameOver=true with birdX=5 and birdY=51 overlapping the pipe.
    ## A02 = public Game()
    ## A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
    ## A05 = public void tick()
    ## A10 = public boolean isGameOver()
    ## A07 = public int getBirdY()
    ## A06 = public int getBirdX()
    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assertTrue(game.isGameOver(), "Game Over should be true");
        assertEquals(51, game.getBirdY(), "Bird Y should be 51 after collision");
        assertEquals(5, game.getBirdX(), "Bird X should remain at 5");
    }

    ## Test scoring on trailing edge: addPipeAt(5,0,100) then two ticks => score==1, gameOver==false, birdY progresses 50->51->53.
    ## A02 = public Game()
    ## A11 = public void addPipeAt(int x, int gapStart, int gapEnd)
    ## A05 = public void tick()
    ## A09 = public int getScore()
    ## A10 = public boolean isGameOver()
    ## A07 = public int getBirdY()
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);

        game.tick(); // First tick
        assertFalse(game.isGameOver(), "Game Over should be false after the first tick");
        assertEquals(50, game.getBirdY(), "Bird Y should be 50 after the first tick");

        game.tick(); // Second tick
        assertFalse(game.isGameOver(), "Game Over should be false after the second tick");
        assertEquals(1, game.getScore(), "Score should be 1 after the second tick where pipe edge crosses");
        assertEquals(53, game.getBirdY(), "Bird Y should be 53 after the second tick where pipe edge crosses");
    }
}