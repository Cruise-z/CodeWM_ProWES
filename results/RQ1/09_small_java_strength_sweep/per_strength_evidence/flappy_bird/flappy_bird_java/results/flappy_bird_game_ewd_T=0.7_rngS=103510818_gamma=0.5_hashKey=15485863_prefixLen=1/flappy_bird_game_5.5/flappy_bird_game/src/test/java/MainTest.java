// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setup() {
        game = new Main.Game();
    }

    @Test
    public void testMainReturnsAndInitialState() {
        game.reset();
        
        assert game.getBirdX() == 5 : "Bird X should be 5 at the start";
        assert game.getBirdY() == 50 : "Bird Y should be 50 at the start";
        assert game.getVy() == 0 : "Bird vertical velocity vy should be 0 at the start";
        assert game.getScore() == 0 : "Score should be 0 at the start";
        assert !game.isGameOver() : "gameOver should be false at the start";
        assert game.getPipeCount() == 0 : "Pipe count should be 0 at the start";
    }

    @Test
    public void testFlapPhysics() {
        game.flap();
        game.tick();

        assert game.getVy() == -4 : "After a flap and one tick, vy should be -4";
        assert game.getBirdY() == 46 : "After a flap and one tick, birdY should be 46";
    }

    @Test
    public void testCollisionInclusive() {
        game.addPipeAt(6, 0, 10);
        game.tick();

        assert game.isGameOver() : "After adding a pipe at x=6, gap [0,10] then one tick, the game should be over";
        assert game.getBirdY() == 51 : "After adding a pipe at x=6, gap [0,10] then one tick, birdY should be 51";
        assert game.getBirdX() == 5 : "After adding a pipe at x=6, gap [0,10] then one tick, birdX should be 5";
    }

    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();

        assert game.getScore() == 1 : "After adding a pipe at x=5, gap [0,100] then two ticks, score should be 1";
        assert !game.isGameOver() : "After adding a pipe at x=5, gap [0,100] then two ticks, the game should not be over";
        assert game.getBirdY() == 53 : "After adding a pipe at x=5, gap [0,100] then two ticks, birdY should progress from 50->51->53";
    }
}