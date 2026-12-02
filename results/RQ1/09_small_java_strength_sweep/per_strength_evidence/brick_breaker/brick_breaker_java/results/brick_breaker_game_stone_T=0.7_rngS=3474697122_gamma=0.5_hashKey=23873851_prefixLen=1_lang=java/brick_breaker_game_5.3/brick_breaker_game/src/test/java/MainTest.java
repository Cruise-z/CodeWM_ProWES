import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No assertions needed as main() should return normally without IO or exceptions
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

        // Assertions for the score, lives, level clearance, and brick count
        assertEquals(100, engine.getScore(), "Score must increase by 100 points after brick collision.");
        assertEquals(3, engine.getLives(), "Lives must stay unchanged after brick collision.");
        assertEquals(true, engine.isLevelCleared(), "Level must be marked as cleared after the last brick is removed.");
        assertEquals(0, engine.getBrickCount(), "Bricks count must become zero as there was only one brick and it was hit.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        // Assertions for the score, lives, and level clearance after ball drop
        assertEquals(0, engine.getScore(), "Score must stay 0 as there were no bricks hit.");
        assertEquals(2, engine.getLives(), "Lives must decrement from 3 to 2 upon hitting the bottom boundary.");
        assertEquals(false, engine.isLevelCleared(), "Level must not be marked as cleared after ball drop with no bricks present.");
    }
}