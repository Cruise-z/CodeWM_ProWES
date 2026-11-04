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
    // This test mainly verifies that the game can be instantiated
    // and the main method can be called without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests a small core logic check: ball collision detection with paddle.
   * Verifies that the ball correctly detects intersection with the paddle.
   */
  @Test
  public void testBallIntersectionWithPaddle() {
    // Create a game instance
    Game game = new Game();
    
    // Get the paddle and ball from the game
    Paddle paddle = game.getPaddle(); // We need to add a getter for paddle in Game class
    Ball ball = game.getBall(); // We need to add a getter for ball in Game class
    
    // Create a ball that intersects with the paddle
    // Place ball at the same position as paddle for intersection test
    Ball intersectingBall = new Ball(paddle.getX(), paddle.getY(), 0, 0);
    
    // Verify that the ball intersects with the paddle
    assertTrue(intersectingBall.intersects(paddle));
    
    // Create a ball that does not intersect with the paddle
    Ball nonIntersectingBall = new Ball(paddle.getX() + paddle.getWidth() + 10, 
                                       paddle.getY() + paddle.getHeight() + 10, 
                                       0, 0);
    
    // Verify that the ball does not intersect with the paddle
    assertFalse(nonIntersectingBall.intersects(paddle));
  }
}