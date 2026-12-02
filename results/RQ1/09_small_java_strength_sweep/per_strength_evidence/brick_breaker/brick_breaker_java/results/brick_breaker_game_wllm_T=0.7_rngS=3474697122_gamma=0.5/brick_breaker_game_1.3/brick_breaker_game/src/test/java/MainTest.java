import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No setup needed as main() does not modify global state and returns normally without IO or exceptions
        Main.main(new String[0]);
        // No assertions needed as the main method contract is to return normally
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Add a single brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at (5, 4) with velocity (0, -1)
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // Expected results: score=100, lives=3, levelCleared=true, brickCount=0
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5, 9) with velocity (0, 1)
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // Expected results: lives=2, score=0, levelCleared=false
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop");
    }
}