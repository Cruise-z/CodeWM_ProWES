import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainReturnsAndInitialState() {
        // This test ensures that Main.main returns normally and that a new Game object has the specified initial state and an empty pipe list.
        Main.main(new String[]{});
        Main.Game game = new Main.Game();
        assertEquals(5, game.getBirdX(), "Initial birdX should be 5");
        assertEquals(50, game.getBirdY(), "Initial birdY should be 50");
        assertEquals(0, game.getVy(), "Initial vy should be 0");
        assertEquals(0, game.getScore(), "Initial score should be 0");
        assertFalse(game.isGameOver(), "Initial gameOver should be false");
        assertEquals(0, game.getPipeCount(), "Initial pipeCount should be 0");
    }

    @Test
    public void testFlapPhysics() {
        // This test ensures that one flap then one tick produces vy=-4 and birdY=46.
        Main.Game game = new Main.Game();
        game.flap();
        game.tick();
        assertEquals(-4, game.getVy(), "vy after one flap and one tick should be -4");
        assertEquals(46, game.getBirdY(), "birdY after one flap and one tick should be 46");
    }

    @Test
    public void testCollisionInclusive() {
        // This test ensures that with addPipeAt(6,0,10) then one tick, the pipe moves to x=5, birdY becomes 51 and birdX=5 overlaps the pipe; outside gap => isGameOver()==true; getBirdY()==51; getBirdX()==5.
        Main.Game game = new Main.Game();
        game.addPipeAt(6, 0, 10);
        game.tick();
        assertTrue(game.isGameOver(), "gameOver should be true after one tick with pipe at x=6 and gap [0,10]");
        assertEquals(51, game.getBirdY(), "birdY should be 51 after one tick with pipe at x=6 and gap [0,10]");
        assertEquals(5, game.getBirdX(), "birdX should be 5 after one tick with pipe at x=6 and gap [0,10]");
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        // This test ensures that with addPipeAt(5,0,100), after two ticks the trailing edge equals birdX and score==1; isGameOver()==false; birdY progresses 50->51->53.
        Main.Game game = new Main.Game();
        game.addPipeAt(5, 0, 100);
        game.tick();
        assertEquals(51, game.getBirdY(), "birdY should be 51 after one tick with pipe at x=5 and gap [0,100]");
        assertFalse(game.isGameOver(), "gameOver should be false after one tick with pipe at x=5 and gap [0,100]");
        assertEquals(0, game.getScore(), "score should be 0 after one tick with pipe at x=5 and gap [0,100]");
        
        game.tick();
        assertEquals(53, game.getBirdY(), "birdY should be 53 after two ticks with pipe at x=5 and gap [0,100]");
        assertFalse(game.isGameOver(), "gameOver should be false after two ticks with pipe at x=5 and gap [0,100]");
        assertEquals(1, game.getScore(), "score should be 1 after two ticks with pipe at x=5 and gap [0,100]");
    }
}