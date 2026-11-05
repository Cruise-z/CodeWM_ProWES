/**
 * Test class for the Main class to verify basic runtime wiring and
 * one small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

  /**
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Since Main.start() contains an infinite loop, we just test
    // that the instantiation and basic setup works
    Main main = new Main();
    assertNotNull(main);
    assertNotNull(main.game);
  }

  /**
   * Test the core game logic by checking if the Game object can be created
   * and has the expected number of bricks initialized.
   */
  @Test
  public void testGameInitialization() {
    Game game = new Game();
    assertNotNull(game);
    
    // Check that bricks array is properly initialized with correct size
    assertEquals(50, game.getBricks().length);
    
    // Check that paddle and ball are initialized
    assertNotNull(game.getPaddle());
    assertNotNull(game.getBall());
  }
}