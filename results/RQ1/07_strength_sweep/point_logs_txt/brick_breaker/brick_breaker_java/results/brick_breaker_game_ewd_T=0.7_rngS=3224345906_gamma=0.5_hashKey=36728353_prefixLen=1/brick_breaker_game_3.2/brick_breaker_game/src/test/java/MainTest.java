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
  public void testMainInitialization() {
    // Simply creating an instance of Main should not throw any exceptions
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
  }

  /**
   * Test the core Game logic by verifying that the game can be started
   * and basic game components are created correctly.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements");
    
    // Verify that the first brick is created correctly
    assertNotNull(game.bricks[0], "First brick should be created");
    assertEquals(50, game.bricks[0].getX(), "First brick X position should be 50");
    assertEquals(50, game.bricks[0].getY(), "First brick Y position should be 50");
    
    // Verify that the last brick is created correctly
    assertNotNull(game.bricks[49], "Last brick should be created");
    assertEquals(725, game.bricks[49].getX(), "Last brick X position should be 725");
    assertEquals(170, game.bricks[49].getY(), "Last brick Y position should be 170");
  }
}