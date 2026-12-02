
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions.
        // It does not check any internal state because the main method does not expose state directly.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score after brick hit should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain unchanged");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the last brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "Lives should be decremented by 1 after ball drops");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drops");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when ball drops without hitting any brick");
    }
}