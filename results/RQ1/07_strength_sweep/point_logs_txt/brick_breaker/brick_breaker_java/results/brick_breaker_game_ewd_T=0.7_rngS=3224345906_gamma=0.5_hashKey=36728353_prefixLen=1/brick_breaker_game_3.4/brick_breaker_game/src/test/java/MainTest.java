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
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass());
    
    // Verify that the paddle is initialized correctly
    Paddle paddle = game.getClass().getDeclaredFields()[0].getType().cast(game);
    assertNotNull(paddle);
    
    // Verify that the ball is initialized correctly
    Ball ball = game.getClass().getDeclaredFields()[1].getType().cast(game);
    assertNotNull(ball);
    
    // Verify that the bricks array is initialized correctly
    Brick[] bricks = game.getClass().getDeclaredFields()[2].getType().cast(game);
    assertNotNull(bricks);
    assertEquals(50, bricks.length); // 10 bricks per row * 5 rows
  }

  /**
   * Tests a small core logic check: ball movement and collision detection.
   * This ensures basic game mechanics work as expected.
   */
  @Test
  public void testBallMovementAndCollisionDetection() {
    // Create a ball at a known position
    Ball ball = new Ball(100, 100, 5, 5);
    
    // Move the ball
    ball.move();
    
    // Check that the ball moved correctly
    assertEquals(105, ball.getX());
    assertEquals(105, ball.getY());
    
    // Create a paddle at a known position
    Paddle paddle = new Paddle(90, 120);
    
    // Check for intersection (should be true since ball is near paddle)
    assertTrue(ball.intersects(paddle));
    
    // Move ball to a position where it should not intersect
    ball = new Ball(200, 200, 5, 5);
    assertFalse(ball.intersects(paddle));
    
    // Test bounce functionality
    ball = new Ball(10, 100, -5, 5);
    ball.bounceX();
    assertEquals(5, ball.getDx()); // Should be positive after bounce
    
    ball = new Ball(100, 10, 5, -5);
    ball.bounceY();
    assertEquals(5, ball.getDy()); // Should be positive after bounce
  }
}