/**
 * Test class for the Main class to verify basic runtime wiring and
 * one small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitialization() {
    // Simply creating an instance of Main should not throw any exceptions
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
  }

  /**
   * Tests a small core logic check - verifies that the Game object can be created
   * and has the expected number of bricks initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized with the correct size
    assertEquals(50, game.getBricks().length, "There should be 50 bricks in total (10x5)");
    
    // Verify that some bricks are created (not null)
    assertNotNull(game.getBricks()[0], "First brick should be initialized");
    assertNotNull(game.getBricks()[49], "Last brick should be initialized");
    
    // Verify that the paddle and ball are initialized
    assertNotNull(game.getPaddle(), "Paddle should be initialized");
    assertNotNull(game.getBall(), "Ball should be initialized");
  }
}