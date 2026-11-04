/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction.
 */
public class Brick {
  /** X coordinate of the brick's top-left corner. */
  private int x;
  
  /** Y coordinate of the brick's top-left corner. */
  private int y;
  
  /** Width of the brick. */
  private int width;
  
  /** Height of the brick. */
  private int height;
  
  /** Indicates whether the brick is destroyed. */
  private boolean destroyed;
  
  /**
   * Constructs a new Brick with the specified position and dimensions.
   *
   * @param x x coordinate of the brick's top-left corner
   * @param y y coordinate of the brick's top-left corner
   * @param width width of the brick
   * @param height height of the brick
   */
  public Brick(int x, int y, int width, int height) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.destroyed = false;
  }
  
  /**
   * Destroys the brick by marking it as destroyed.
   * In a real implementation, this might also trigger visual effects.
   */
  public void destroy() {
    this.destroyed = true;
  }
  
  /**
   * Checks if the brick has been destroyed.
   *
   * @return true if the brick is destroyed, false otherwise
   */
  public boolean isDestroyed() {
    return this.destroyed;
  }
  
  /**
   * Gets the current x coordinate of the brick.
   *
   * @return x coordinate
   */
  public int getX() {
    return this.x;
  }
  
  /**
   * Gets the current y coordinate of the brick.
   *
   * @return y coordinate
   */
  public int getY() {
    return this.y;
  }
  
  /**
   * Gets the width of the brick.
   *
   * @return width
   */
  public int getWidth() {
    return this.width;
  }
  
  /**
   * Gets the height of the brick.
   *
   * @return height
   */
  public int getHeight() {
    return this.height;
  }
}