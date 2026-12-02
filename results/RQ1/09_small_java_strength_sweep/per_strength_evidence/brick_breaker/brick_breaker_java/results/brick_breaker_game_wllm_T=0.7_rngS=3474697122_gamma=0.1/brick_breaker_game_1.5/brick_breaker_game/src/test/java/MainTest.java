
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main() returns normally without exceptions.
        Main.main(new String[0]);
        // Since Main.main() does not return anything and does not have any observable side effects,
        // we simply call it and ensure no exceptions are thrown.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: one brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Expected results: score=100, lives=3, levelCleared=true, brickCount=0
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: no bricks, ball at (5,9) with velocity (0,+1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick
        engine.tick(Main.Move.NONE);

        // Expected results: lives=2, score=0, levelCleared=false
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop without hitting bricks");
    }
}