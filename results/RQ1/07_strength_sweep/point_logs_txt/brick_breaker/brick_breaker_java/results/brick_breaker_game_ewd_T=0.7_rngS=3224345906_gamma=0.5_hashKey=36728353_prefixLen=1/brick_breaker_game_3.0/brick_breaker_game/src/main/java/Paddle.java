/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
  /** X coordinate of the paddle's top-left corner. */
  private double x;
  
  /** Y coordinate of the paddle's top-left corner. */
  private double y;
  
  /** Width of the paddle. */
  private final double width;
  
  /** Height of the paddle. */
  private final double height;
  
  /** Speed at which the paddle moves. */
  private static final double SPEED = 5.0;

  /**
   * Constructs a new Paddle with the specified position and dimensions.
   *
   * @param x      the x coordinate of the paddle's top-left corner
   * @param y      the y coordinate of the paddle's top-left corner
   * @param width  the width of the paddle
   * @param height the height of the paddle
   */
  public Paddle(double x, double y, double width, double height) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
  }

  /**
   * Default constructor that creates a paddle at the bottom center of the screen
   * with standard dimensions.
   *
   * @param x      the x coordinate of the paddle's top-left corner
   * @param y      the y coordinate of the paddle's top-left corner
   */
  public Paddle(double x, double y) {
    this(x, y, 100.0, 10.0);
  }

  /**
   * Moves the paddle to the left.
   * The paddle cannot move beyond the left edge of the window.
   */
  public void moveLeft() {
    this.x = Math.max(0, this.x - SPEED);
  }

  /**
   * Moves the paddle to the right.
   * The paddle cannot move beyond the right edge of the window.
   */
  public void moveRight() {
    // Assuming a window width of 800, adjust accordingly if different
    final double WINDOW_WIDTH = 800.0;
    this.x = Math.min(WINDOW_WIDTH - this.width, this.x + SPEED);
  }

  /**
   * Moves the paddle based on keyboard input.
   * This method is called by the game loop to update the paddle's position.
   */
  public void move() {
    // In a full implementation, this would respond to keyboard input
    // For now, it's a placeholder that could be extended
  }

  /**
   * Gets the x coordinate of the paddle's top-left corner.
   *
   * @return the x coordinate
   */
  public double getX() {
    return x;
  }

  /**
   * Gets the y coordinate of the paddle's top-left corner.
   *
   * @return the y coordinate
   */
  public double getY() {
    return y;
  }

  /**
   * Gets the width of the paddle.
   *
   * @return the width
   */
  public double getWidth() {
    return width;
  }

  /**
   * Gets the height of the paddle.
   *
   * @return the height
   */
  public double getHeight() {
    return height;
  }
}