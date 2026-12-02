import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main returns normally without throwing an exception.
        Main.main(new String[0]);
        // Since Main.main does not return anything and performs no IO or exceptions, we cannot assert much more here.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Action: Perform one tick with no movement.
        engine.tick(Main.Move.NONE);

        // Assertions: Score should be 100, lives should be 3, level should be cleared, and brick count should be 0.
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Action: Perform one tick with no movement.
        engine.tick(Main.Move.NONE);

        // Assertions: Lives should be 2, score should be 0, level should not be cleared.
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertEquals(false, engine.isLevelCleared());
    }
}