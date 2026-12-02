import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]); // Main returns normally without an exception.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): score=100.");
        assertEquals(3, engine.getLives(), "One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): lives=3.");
        assertEquals(true, engine.isLevelCleared(), "One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): levelCleared=true.");
        assertEquals(0, engine.getBrickCount(), "One brick at (5,3) with durability 1; ball at (5,4) with velocity (0,-1); after tick(NONE): brickCount=0.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(2, engine.getLives(), "With no bricks, ball at (5,9) velocity (0,+1); after tick(NONE): lives=2.");
        assertEquals(0, engine.getScore(), "With no bricks, ball at (5,9) velocity (0,+1); after tick(NONE): score=0.");
        assertEquals(false, engine.isLevelCleared(), "With no bricks, ball at (5,9) velocity (0,+1); after tick(NONE): levelCleared=false.");
    }
}