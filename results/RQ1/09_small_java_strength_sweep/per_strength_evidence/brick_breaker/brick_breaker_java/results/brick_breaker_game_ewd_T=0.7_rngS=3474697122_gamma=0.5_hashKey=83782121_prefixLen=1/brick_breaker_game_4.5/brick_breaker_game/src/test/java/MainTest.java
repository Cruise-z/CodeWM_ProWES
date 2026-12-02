import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

  @Test
  void testMainEntrypoint() {
    Main.main(new String[0]);  // Main returns normally without an exception.
  }

  @Test
  void testBrickHitScoresAndClearsLevel() {
    Main.Engine engine = new Main.Engine();
    engine.reset();
    engine.clearBricks();
    engine.addBrick(5, 3, 1);
    engine.setBall(5, 4, 0, -1);
    engine.tick(Main.Move.NONE);

    assertEquals(100, engine.getScore(), "Expected score of 100 after one-brick collision");
    assertEquals(3, engine.getLives(), "Expected lives unchanged after one-brick collision");
    assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared");
    assertEquals(0, engine.getBrickCount(), "Expected brick count zero after one-brick collision");
  }

  @Test
  void testBallDropDecrementsLives() {
    Main.Engine engine = new Main.Engine();
    engine.reset();
    engine.clearBricks();
    engine.setBall(5, 9, 0, 1);
    engine.tick(Main.Move.NONE);

    assertEquals(2, engine.getLives(), "Expected lives decreased by 1 due to bottom crossing");
    assertEquals(0, engine.getScore(), "Expected score to stay 0 after ball drop");
    assertEquals(false, engine.isLevelCleared(), "Expected level to be false after ball drop");
  }
}