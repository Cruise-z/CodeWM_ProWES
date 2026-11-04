/**
 * Test class for the Main class to verify basic runtime wiring and
 * a small core logic check.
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
   * Tests that the Game class can be instantiated and its core methods can be called.
   * This is a small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Creating a Game instance should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game.paddle, "Paddle should be initialized");
    assertNotNull(game.ball, "Ball should be initialized");
    assertNotNull(game.bricks, "Bricks array should be initialized");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements");
    
    // Verify that the paddle and ball are at their expected initial positions
    assertEquals(350, game.paddle.getX(), "Paddle X position should be 350");
    assertEquals(550, game.paddle.getY(), "Paddle Y position should be 550");
    assertEquals(400, game.ball.getX(), "Ball X position should be 400");
    assertEquals(300, game.ball.getY(), "Ball Y position should be 300");
  }
}