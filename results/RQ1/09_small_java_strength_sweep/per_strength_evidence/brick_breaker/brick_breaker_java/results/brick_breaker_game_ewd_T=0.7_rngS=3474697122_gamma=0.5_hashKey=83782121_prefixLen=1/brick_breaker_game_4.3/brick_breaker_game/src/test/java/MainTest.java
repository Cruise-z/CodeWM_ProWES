import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

  @Test
  void testMainEntrypoint() {
    Main.main(new String[0]);  // Main returns normally without an exception.
    // No assertions needed for entry point, it must simply not throw an exception.
  }

  @Test
  void testBrickHitScoresAndClearsLevel() {
    Main.Engine engine = new Main.Engine();
    engine.reset();
    engine.clearBricks();
    engine.addBrick(5, 3, 1);
    engine.setBall(5, 4, 0, -1);
    engine.tick(Main.Move.NONE);

    assertEquals(100, engine.getScore(), "Expected score to be 100 after brick hit.");
    assertEquals(3, engine.getLives(), "Expected lives to stay 3 after brick hit.");
    assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared after removing last brick.");
    assertEquals(0, engine.getBrickCount(), "Expected brick count to be zero after removing last brick.");
  }

  @Test
  void testBallDropDecrementsLives() {
    Main.Engine engine = new Main.Engine();
    engine.reset();
    engine.clearBricks();
    engine.setBall(5, 9, 0, 1);
    engine.tick(Main.Move.NONE);

    assertEquals(2, engine.getLives(), "Expected lives to be decremented to 2 after ball drops.");
    assertEquals(0, engine.getScore(), "Expected score to stay 0 after ball drops.");
    assertEquals(false, engine.isLevelCleared(), "Expected level to stay not cleared after ball drops.");
  }
}