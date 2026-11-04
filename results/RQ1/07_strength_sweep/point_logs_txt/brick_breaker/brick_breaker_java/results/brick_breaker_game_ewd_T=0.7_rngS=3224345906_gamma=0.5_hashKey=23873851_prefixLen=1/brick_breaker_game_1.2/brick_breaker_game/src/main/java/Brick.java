/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position, dimensions, and destruction logic.
 */
public class Brick {
    /** X coordinate of the brick's position. */
    private double x;
    
    /** Y coordinate of the brick's position. */
    private double y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Color of the brick. */
    private BrickColor color;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position with given dimensions and color.
     *
     * @param x      initial x coordinate of the brick
     * @param y      initial y coordinate of the brick
     * @param width  width of the brick
     * @param height height of the brick
     * @param color  color of the brick
     */
    public Brick(double x, double y, int width, int height, BrickColor color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * Once destroyed, the brick should not be rendered or interacted with.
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
        return destroyed;
    }
    
    /**
     * Gets the current x coordinate of the brick.
     *
     * @return the x coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the brick.
     *
     * @return the y coordinate of the brick
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the color of the brick.
     *
     * @return the color of the brick
     */
    public BrickColor getColor() {
        return color;
    }
}