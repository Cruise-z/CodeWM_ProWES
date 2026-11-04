/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
  /** X coordinate of the ball's top-left corner. */
  private int x;
  
  /** Y coordinate of the ball's top-left corner. */
  private int y;
  
  /** Width of the ball. */
  private static final int WIDTH = 10;
  
  /** Height of the ball. */
  private static final int HEIGHT = 10;
  
  /** Horizontal velocity of the ball. */
  private int dx;
  
  /** Vertical velocity of the ball. */
  private int dy;
  
  /** Minimum x coordinate (left boundary). */
  private static final int MIN_X = 0;
  
  /** Maximum x coordinate (right boundary). */
  private static final int MAX_X = 800 - WIDTH;
  
  /** Minimum y coordinate (top boundary). */
  private static final int MIN_Y = 0;
  
  /** Maximum y coordinate (bottom boundary). */
  private static final int MAX_Y = 600 - HEIGHT;
  
  /**
   * Constructs a new Ball with the specified initial position and velocity.
   *
   * @param x the initial x coordinate of the ball
   * @param y the initial y coordinate of the ball
   * @param dx the initial horizontal velocity of the ball
   * @param dy the initial vertical velocity of the ball
   */
  public Ball(int x, int y, int dx, int dy) {
    this.x = x;
    this.y = y;
    this.dx = dx;
    this.dy = dy;
  }
  
  /**
   * Updates the ball's position based on its velocity.
   */
  public void move() {
    x += dx;
    y += dy;
  }
  
  /**
   * Changes the ball's horizontal velocity direction.
   */
  public void bounceX() {
    dx = -dx;
  }
  
  /**
   * Changes the ball's vertical velocity direction.
   */
  public void bounceY() {
    dy = -dy;
  }
  
  /**
   * Sets the horizontal velocity of the ball.
   *
   * @param dx the new horizontal velocity
   */
  public void setDx(int dx) {
    this.dx = dx;
  }
  
  /**
   * Gets the current x coordinate of the ball.
   *
   * @return the x coordinate
   */
  public int getX() {
    return x;
  }
  
  /**
   * Gets the current y coordinate of the ball.
   *
   * @return the y coordinate
   */
  public int getY() {
    return y;
  }
  
  /**
   * Gets the width of the ball.
   *
   * @return the width
   */
  public int getWidth() {
    return WIDTH;
  }
  
  /**
   * Gets the height of the ball.
   *
   * @return the height
   */
  public int getHeight() {
    return HEIGHT;
  }
  
  /**
   * Checks if the ball intersects with another object (like paddle or brick).
   *
   * @param other the object to check intersection with
   * @return true if the ball intersects with the other object, false otherwise
   */
  public boolean intersects(GameObject other) {
    if (other == null) {
      return false;
    }
    
    return x < other.getX() + other.getWidth() &&
           x + WIDTH > other.getX() &&
           y < other.getY() + other.getHeight() &&
           y + HEIGHT > other.getY();
  }
}