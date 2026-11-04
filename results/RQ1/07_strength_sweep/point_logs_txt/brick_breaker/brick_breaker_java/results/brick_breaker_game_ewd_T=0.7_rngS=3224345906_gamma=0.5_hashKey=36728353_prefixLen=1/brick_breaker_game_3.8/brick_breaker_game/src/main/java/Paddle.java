/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
  /** X coordinate of the paddle's position. */
  private int x;
  
  /** Y coordinate of the paddle's position. */
  private int y;
  
  /** Width of the paddle. */
  private static final int WIDTH = 100;
  
  /** Height of the paddle. */
  private static final int HEIGHT = 20;
  
  /** Speed at which the paddle moves. */
  private static final int SPEED = 5;
  
  /**
   * Constructs a new Paddle with the specified initial position.
   *
   * @param x the initial x coordinate of the paddle
   * @param y the initial y coordinate of the paddle
   */
  public Paddle(int x, int y) {
    this.x = x;
    this.y = y;
  }
  
  /**
   * Moves the paddle based on user input or game logic.
   * In a real implementation, this method would respond to keyboard input,
   * but for now it demonstrates the concept of paddle movement.
   */
  public void move() {
    // In a full implementation, this would check for input keys and update position accordingly
    // For now, we'll leave it empty as the actual movement logic would depend on input handling
    // which is outside the scope of this core domain logic module
    
    // Example of what the implementation might look like:
    // if (leftKeyPressed) {
    //     x -= SPEED;
    // }
    // if (rightKeyPressed) {
    //     x += SPEED;
    // }
    //
    // Ensure paddle stays within window boundaries
    // x = Math.max(0, Math.min(x, WINDOW_WIDTH - WIDTH));
  }
  
  /**
   * Gets the current x coordinate of the paddle.
   *
   * @return the x coordinate
   */
  public int getX() {
    return x;
  }
  
  /**
   * Gets the current y coordinate of the paddle.
   *
   * @return the y coordinate
   */
  public int getY() {
    return y;
  }
  
  /**
   * Gets the width of the paddle.
   *
   * @return the width
   */
  public int getWidth() {
    return WIDTH;
  }
  
  /**
   * Gets the height of the paddle.
   *
   * @return the height
   */
  public int getHeight() {
    return HEIGHT;
  }
}