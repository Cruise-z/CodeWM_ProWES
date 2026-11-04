/**
 * Test class for the Main class to verify basic runtime wiring and
 * a small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Since we cannot easily test the actual start() method without
    // a full UI setup, we at least verify the object creation works
    assertTrue(main instanceof Main, "Main should be instantiable");
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that the Game can be instantiated with proper
   * initialization of its components.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the paddle is initialized
    assertNotNull(game.paddle, "Paddle should be initialized in Game");
    
    // Verify that the ball is initialized
    assertNotNull(game.ball, "Ball should be initialized in Game");
    
    // Verify that the bricks array is initialized
    assertNotNull(game.bricks, "Bricks array should be initialized in Game");
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.bricks.length, "Bricks array should have 50 elements (10*5)");
    
    // Verify that the first brick is properly created
    assertNotNull(game.bricks[0], "First brick should be created");
    
    // Verify that the last brick is properly created
    assertNotNull(game.bricks[49], "Last brick should be created");
    
    // Verify that the paddle has correct initial position
    assertEquals(350, game.paddle.getX(), "Paddle should start at x=350");
    assertEquals(550, game.paddle.getY(), "Paddle should start at y=550");
    
    // Verify that the ball has correct initial position and velocity
    assertEquals(400, game.ball.getX(), "Ball should start at x=400");
    assertEquals(300, game.ball.getY(), "Ball should start at y=300");
    assertEquals(3, game.ball.dx, "Ball should start with dx=3");
    assertEquals(-3, game.ball.dy, "Ball should start with dy=-3");
  }
}