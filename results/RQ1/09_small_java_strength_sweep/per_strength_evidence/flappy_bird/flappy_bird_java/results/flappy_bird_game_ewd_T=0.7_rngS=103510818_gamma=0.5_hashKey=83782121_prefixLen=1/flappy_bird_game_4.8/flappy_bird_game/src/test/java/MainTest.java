import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    testMainReturnsAndInitialState() {
        assertEquals(5, game.getBirdX(), "Initial Bird X must be 5");
        assertEquals(50, game.getBirdY(), "Initial Bird Y must be 50");
        assertEquals(0, game.getVy(), "Initial Vy must be 0");
        assertEquals(0, game.getScore(), "Initial Score must be 0");
        assertFalse(game.isGameOver(), "Initial gameOver state must be false");
        assertEquals(0, game.getPipeCount(), "Initial pipe count must be 0");
    }

    @Test
    testFlapPhysics() {
        game.flap(); // Sets initial velocity to -5
        assertEquals(-5, game.getVy(), "After flap, vy must be -5");
        game.tick();
        assertEquals(-4, game.getVy(), "After first tick, vy must be -4");
        assertEquals(5, game.getBirdX(), "BirdX must not change after tick");
        assertEquals(46, game.getBirdY(), "After first tick, Bird Y must be 46");
    }

    @Test
    testCollisionInclusive() {
        game.addPipeAt(6, 0, 10); // Pipe starting at x=6 with gap from y=0 to 10
        assertEquals(1, game.getPipeCount(), "One pipe is present");
        game.tick();
        assertTrue(game.isGameOver(), "After first tick with pipe present, gameOver must be true");
        assertEquals(5, game.getBirdX(), "BirdX must not change after tick");
        assertEquals(51, game.getBirdY(), "After first tick with pipe present, Bird Y must be 51");
    }

    @Test
    testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100); // Pipe starting at x=5 with gap from y=0 to 100
        assertEquals(1, game.getPipeCount(), "One pipe is present");
        game.tick();
        assertEquals(6, game.pipes.get(0).x, "After first tick, pipe's left edge x position must be 6");
        assertEquals(0, game.getScore(), "After first tick, score must not increase");
        assertFalse(game.isGameOver(), "After first tick, gameOver state must not be true");
        assertEquals(5, game.getBirdX(), "BirdX must not change after tick");
        assertEquals(51, game.getBirdY(), "After first tick, Bird Y must progress from 50 to 51");

        game.tick();
        assertEquals(5, game.pipes.get(0).x, "After second tick, pipe's left edge x position must be 5");
        assertEquals(1, game.getScore(), "After second tick, score must increase by 1");
        assertFalse(game.isGameOver(), "After second tick, gameOver state must not be true");
        assertEquals(5, game.getBirdX(), "BirdX must not change after tick");
        assertEquals(53, game.getBirdY(), "After second tick, Bird Y must progress from 51 to 53");

        game.tick();
        assertEquals(3, game.pipes.get(0).x, "After third tick, pipe's left edge x position must be 3");
        assertEquals(1, game.getScore(), "After third tick, score must not increase again");
        assertFalse(game.isGameOver(), "After third tick, gameOver state must not be true");
        assertEquals(5, game.getBirdX(), "BirdX must not change after tick");
        assertEquals(56, game.getBirdY(), "After third tick, Bird Y must progress from 53 to 56");
    }
}