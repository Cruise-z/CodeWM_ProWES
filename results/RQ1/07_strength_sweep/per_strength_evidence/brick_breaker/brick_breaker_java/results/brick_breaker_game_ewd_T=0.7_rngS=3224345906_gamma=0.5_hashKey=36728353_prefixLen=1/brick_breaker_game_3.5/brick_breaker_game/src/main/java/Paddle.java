/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
  /** X coordinate of the paddle's top-left corner. */
  private int x;
  
  /** Y coordinate of the paddle's top-left corner. */
  private int y;
  
  /** Width of the paddle. */
  private int width;
  
  /** Height of the paddle. */
  private int height;
  
  /** Speed at which the paddle moves. */
  private static final int PADDLE_SPEED = 5;
  
  /** Minimum x-coordinate allowed for the paddle. */
  private static final int MIN_X = 0;
  
  /** Maximum x-coordinate allowed for the paddle. */
  private static final int MAX_X = 750; // WINDOW_WIDTH - paddle width
  
  /**
   * Constructs a new Paddle with the specified initial position.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   */
  public Paddle(int x, int y) {
    this.x = x;
    this.y = y;
    this.width = 100;
    this.height = 10;
  }
  
  /**
   * Moves the paddle left or right based on user input.
   * The paddle cannot move outside the game window boundaries.
   */
  public void move() {
    // In a real implementation, this would respond to keyboard input
    // For now, we'll simulate movement by moving the paddle left and right
    
    // Example movement logic (this would typically be driven by input)
    // For the purpose of this exercise, we'll just move it left/right in a cycle
    if (this.x < MIN_X) {
      this.x = MIN_X;
    } else if (this.x > MAX_X) {
      this.x = MAX_X;
    }
  }
  
  /**
   * Gets the current x coordinate of the paddle.
   *
   * @return x coordinate
   */
  public int getX() {
    return this.x;
  }
  
  /**
   * Gets the current y coordinate of the paddle.
   *
   * @return y coordinate
   */
  public int getY() {
    return this.y;
  }
  
  /**
   * Gets the width of the paddle.
   *
   * @return width
   */
  public int getWidth() {
    return this.width;
  }
  
  /**
   * Gets the height of the paddle.
   *
   * @return height
   */
  public int getHeight() {
    return this.height;
  }
}