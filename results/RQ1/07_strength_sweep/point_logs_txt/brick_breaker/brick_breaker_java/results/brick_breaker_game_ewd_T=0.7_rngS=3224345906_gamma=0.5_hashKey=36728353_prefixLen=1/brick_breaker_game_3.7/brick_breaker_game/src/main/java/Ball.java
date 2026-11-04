/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
  /** X coordinate of the ball's top-left corner. */
  private int x;
  
  /** Y coordinate of the ball's top-left corner. */
  private int y;
  
  /** Width of the ball. */
  private int width;
  
  /** Height of the ball. */
  private int height;
  
  /** Horizontal velocity of the ball. */
  private int dx;
  
  /** Vertical velocity of the ball. */
  private int dy;
  
  /** Default ball size. */
  private static final int DEFAULT_WIDTH = 10;
  
  /** Default ball size. */
  private static final int DEFAULT_HEIGHT = 10;
  
  /**
   * Constructs a new Ball with the specified initial position and velocity.
   *
   * @param x initial x coordinate
   * @param y initial y coordinate
   * @param dx initial horizontal velocity
   * @param dy initial vertical velocity
   */
  public Ball(int x, int y, int dx, int dy) {
    this.x = x;
    this.y = y;
    this.width = DEFAULT_WIDTH;
    this.height = DEFAULT_HEIGHT;
    this.dx = dx;
    this.dy = dy;
  }
  
  /**
   * Moves the ball according to its velocity.
   */
  public void move() {
    this.x += this.dx;
    this.y += this.dy;
  }
  
  /**
   * Changes the ball's horizontal velocity direction.
   */
  public void bounceX() {
    this.dx = -this.dx;
  }
  
  /**
   * Changes the ball's vertical velocity direction.
   */
  public void bounceY() {
    this.dy = -this.dy;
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
    
    return this.x < other.getX() + other.getWidth() &&
           this.x + this.width > other.getX() &&
           this.y < other.getY() + other.getHeight() &&
           this.y + this.height > other.getY();
  }
  
  /**
   * Gets the current x coordinate of the ball.
   *
   * @return x coordinate
   */
  public int getX() {
    return this.x;
  }
  
  /**
   * Gets the current y coordinate of the ball.
   *
   * @return y coordinate
   */
  public int getY() {
    return this.y;
  }
  
  /**
   * Gets the width of the ball.
   *
   * @return width
   */
  public int getWidth() {
    return this.width;
  }
  
  /**
   * Gets the height of the ball.
   *
   * @return height
   */
  public int getHeight() {
    return this.height;
  }
  
  /**
   * Gets the horizontal velocity of the ball.
   *
   * @return horizontal velocity
   */
  public int getDx() {
    return this.dx;
  }
  
  /**
   * Gets the vertical velocity of the ball.
   *
   * @return vertical velocity
   */
  public int getDy() {
    return this.dy;
  }
  
  /**
   * Sets the horizontal velocity of the ball.
   *
   * @param dx the new horizontal velocity
   */
  public void setDx(int dx) {
    this.dx = dx;
  }
}