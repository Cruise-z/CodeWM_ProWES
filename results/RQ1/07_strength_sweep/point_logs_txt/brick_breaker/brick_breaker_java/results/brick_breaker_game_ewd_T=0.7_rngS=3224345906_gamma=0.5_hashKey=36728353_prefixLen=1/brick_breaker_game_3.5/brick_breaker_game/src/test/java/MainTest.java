/**
 * Test class for the Brick Breaker game.
 * This class tests the basic runtime wiring and one small core logic check.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test mainly verifies that the game can be initialized and started
    // without throwing exceptions. Since the game has a main loop that runs forever,
    // we just check that the initialization doesn't fail.
    
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array is properly initialized with the correct size
    try {
      var bricksField = game.getClass().getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      assertEquals(50, java.lang.reflect.Array.getLength(bricks));
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }

  /**
   * Tests a small core logic check: ball movement and collision detection.
   * Specifically tests that the ball can be moved and interacts correctly with the paddle.
   */
  @Test
  public void testBallMovementAndPaddleCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Get the ball from the game
    Ball ball = game.getClass().getDeclaredFields()[1].getType().cast(game);
    
    // Access private fields using reflection for testing
    try {
      var ballField = game.getClass().getDeclaredField("ball");
      ballField.setAccessible(true);
      Ball actualBall = (Ball) ballField.get(game);
      
      // Store original position
      int originalX = actualBall.getX();
      int originalY = actualBall.getY();
      
      // Move the ball
      actualBall.move();
      
      // Check that the ball has moved
      assertNotEquals(originalX, actualBall.getX());
      assertNotEquals(originalY, actualBall.getY());
      
      // Test collision with paddle - create a test paddle at the same position as the game paddle
      var paddleField = game.getClass().getDeclaredField("paddle");
      paddleField.setAccessible(true);
      Paddle paddle = (Paddle) paddleField.get(game);
      
      // Simulate a collision by placing the ball at the paddle position
      actualBall = new Ball(paddle.getX(), paddle.getY() - actualBall.getHeight(), 
                            actualBall.getDx(), actualBall.getDy());
      
      // Check if the collision method works
      assertTrue(actualBall.intersects(paddle));
      
    } catch (Exception e) {
      fail("Error during ball movement and collision test: " + e.getMessage());
    }
  }
}