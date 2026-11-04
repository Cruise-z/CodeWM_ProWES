/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
  /** X coordinate of the ball's center. */
  private double x;
  
  /** Y coordinate of the ball's center. */
  private double y;
  
  /** Size of the ball (diameter). */
  private final double size;
  
  /** Horizontal speed of the ball. */
  private double dx;
  
  /** Vertical speed of the ball. */
  private double dy;
  
  /** Speed factor for the ball movement. */
  private static final double SPEED_FACTOR = 3.0;
  
  /** Angle of the ball's direction (-0.5 to 0.5). */
  private double angle;

  /**
   * Constructs a new Ball with the specified position and size.
   *
   * @param x      the x coordinate of the ball's center
   * @param y      the y coordinate of the ball's center
   * @param size   the size (diameter) of the ball
   */
  public Ball(double x, double y, double size) {
    this.x = x;
    this.y = y;
    this.size = size;
    this.dx = SPEED_FACTOR;
    this.dy = -SPEED_FACTOR;
    this.angle = 0.0;
  }

  /**
   * Default constructor that creates a ball at the center of the screen
   * with a standard size.
   *
   * @param x the x coordinate of the ball's center
   * @param y the y coordinate of the ball's center
   */
  public Ball(double x, double y) {
    this(x, y, 10.0);
  }

  /**
   * Moves the ball based on its current velocity.
   */
  public void move() {
    this.x += this.dx;
    this.y += this.dy;
  }

  /**
   * Makes the ball bounce off a horizontal surface (like the top or bottom wall).
   */
  public void bounceHorizontal() {
    this.dx = -this.dx;
  }

  /**
   * Makes the ball bounce off a vertical surface (like the left or right wall).
   */
  public void bounceVertical() {
    this.dy = -this.dy;
  }

  /**
   * Sets the angle of the ball's direction.
   *
   * @param angle the new angle (-0.5 to 0.5)
   */
  public void setAngle(double angle) {
    this.angle = angle;
    // Adjust dx based on angle
    this.dx = SPEED_FACTOR * angle;
  }

  /**
   * Checks if the ball intersects with another object (paddle or brick).
   *
   * @param other the object to check intersection with
   * @return true if the ball intersects with the other object, false otherwise
   */
  public boolean intersects(GameObject other) {
    if (other == null) {
      return false;
    }
    
    // Calculate the closest point on the object to the ball
    double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
    double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
    
    // Calculate the distance between the ball's center and the closest point
    double distanceX = this.x - closestX;
    double distanceY = this.y - closestY;
    
    // Calculate the distance squared
    double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if the distance is less than or equal to the ball's radius
    return distanceSquared <= (this.size / 2) * (this.size / 2);
  }

  /**
   * Resets the ball to the specified position.
   *
   * @param x the new x coordinate of the ball's center
   * @param y the new y coordinate of the ball's center
   */
  public void reset(double x, double y) {
    this.x = x;
    this.y = y;
    this.dx = SPEED_FACTOR;
    this.dy = -SPEED_FACTOR;
    this.angle = 0.0;
  }

  /**
   * Gets the x coordinate of the ball's center.
   *
   * @return the x coordinate
   */
  public double getX() {
    return x;
  }

  /**
   * Gets the y coordinate of the ball's center.
   *
   * @return the y coordinate
   */
  public double getY() {
    return y;
  }

  /**
   * Gets the size (diameter) of the ball.
   *
   * @return the size
   */
  public double getSize() {
    return size;
  }
}