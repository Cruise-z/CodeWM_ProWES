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
   * but for simplicity, it moves the paddle horizontally.
   */
  public void move() {
    // For demonstration purposes, we'll move the paddle back and forth
    // In a full implementation, this would respond to keyboard events
    // For now, we just move it left/right in a simple pattern
    if (this.x < 0) {
      this.x = 0;
    } else if (this.x > 800 - WIDTH) {
      this.x = 800 - WIDTH;
    }
    
    // Simple oscillating movement for demo
    this.x += SPEED;
  }
  
  /**
   * Gets the current x coordinate of the paddle.
   *
   * @return the x coordinate
   */
  public int getX() {
    return this.x;
  }
  
  /**
   * Gets the current y coordinate of the paddle.
   *
   * @return the y coordinate
   */
  public int getY() {
    return this.y;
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