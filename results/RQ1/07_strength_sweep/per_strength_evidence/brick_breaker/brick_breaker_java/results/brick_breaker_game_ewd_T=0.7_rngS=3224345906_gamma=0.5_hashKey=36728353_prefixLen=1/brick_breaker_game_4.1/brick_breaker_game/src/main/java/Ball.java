/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
  /** X coordinate of the ball's position. */
  private int x;
  
  /** Y coordinate of the ball's position. */
  private int y;
  
  /** Horizontal velocity of the ball. */
  private int dx;
  
  /** Vertical velocity of the ball. */
  private int dy;
  
  /** Width of the ball. */
  private static final int WIDTH = 20;
  
  /** Height of the ball. */
  private static final int HEIGHT = 20;
  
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
    return this.x < other.getX() + other.getWidth() &&
           this.x + this.getWidth() > other.getX() &&
           this.y < other.getY() + other.getHeight() &&
           this.y + this.getHeight() > other.getY();
  }
}