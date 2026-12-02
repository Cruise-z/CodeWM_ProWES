import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

  @Test
  void testMainEntrypoint() {
    Main.main(new String[0]);  // Main returns normally without an exception.
    // No assertions needed for main as per the contract, it must return normally and perform no IO.
  }

  @Test
  void testBrickHitScoresAndClearsLevel() {
    Main.Engine engine = new Main.Engine();
    engine.reset();
    engine.clearBricks();
    engine.addBrick(5, 3, 1);
    engine.setBall(5, 4, 0, -1);
    engine.tick(Main.Move.NONE);

    assertEquals(100, engine.getScore(), "After brick collision, score should be 100.");
    assertEquals(3, engine.getLives(), "After brick collision, lives should remain 3.");
    assertEquals(true, engine.isLevelCleared(), "After brick collision, level should be cleared.");
    assertEquals(0, engine.getBrickCount(), "After brick collision, brick count should be zero.");
  }

  @Test
  void testBallDropDecrementsLives() {
    Main.Engine engine = new Main.Engine();
    engine.reset();
    engine.clearBricks();
    engine.setBall(5, 9, 0, 1);
    engine.tick(Main.Move.NONE);

    assertEquals(2, engine.getLives(), "After bottom crossing, lives should be decremented to 2.");
    assertEquals(0, engine.getScore(), "After bottom crossing, score should remain 0.");
    assertEquals(false, engine.isLevelCleared(), "After bottom crossing, level should not be cleared.");
  }
}