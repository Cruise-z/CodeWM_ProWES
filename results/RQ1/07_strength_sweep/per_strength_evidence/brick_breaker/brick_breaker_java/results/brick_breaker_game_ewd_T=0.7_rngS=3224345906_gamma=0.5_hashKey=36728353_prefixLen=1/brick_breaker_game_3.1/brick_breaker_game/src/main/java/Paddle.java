/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
  /** X coordinate of the paddle's top-left corner. */
  private int x;
  
  /** Y coordinate of the paddle's top-left corner. */
  private int y;
  
  /** Width of the paddle. */
  private static final int WIDTH = 100;
  
  /** Height of the paddle. */
  private static final int HEIGHT = 10;
  
  /** Speed at which the paddle moves. */
  private static final int SPEED = 5;
  
  /** Minimum x coordinate (left boundary). */
  private static final int MIN_X = 0;
  
  /** Maximum x coordinate (right boundary). */
  private static final int MAX_X = 800 - WIDTH;
  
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
   * Moves the paddle based on keyboard input.
   * In a real implementation, this method would respond to key events,
   * but for simplicity we'll just move it left or right.
   * 
   * For this exercise, we're simulating movement by moving the paddle
   * in one direction continuously. In a full implementation, this would
   * be driven by user input or an AI controller.
   */
  public void move() {
    // Simulate continuous movement to the right
    // In a real game, this would be controlled by user input
    x += SPEED;
    
    // If paddle goes off the right side, wrap around to the left
    if (x > MAX_X) {
      x = MIN_X;
    }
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