/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position, size, color, and destruction logic.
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
    
    /** Indicates whether the brick is alive (not destroyed). */
    private boolean alive;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position with given dimensions and color.
     *
     * @param x x coordinate of the brick's position
     * @param y y coordinate of the brick's position
     * @param width width of the brick
     * @param height height of the brick
     * @param color color of the brick
     */
    public Brick(double x, double y, int width, int height, BrickColor color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.alive = true;
    }
    
    /**
     * Destroys the brick by marking it as not alive.
     * This method should be called when the brick is hit by the ball.
     */
    public void destroy() {
        this.alive = false;
    }
    
    /**
     * Checks if the brick is still alive (not destroyed).
     *
     * @return true if the brick is alive, false otherwise
     */
    public boolean isAlive() {
        return alive;
    }
    
    /**
     * Gets the current x coordinate of the brick.
     *
     * @return x coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the brick.
     *
     * @return y coordinate of the brick
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return width of the brick
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return height of the brick
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the color of the brick.
     *
     * @return color of the brick
     */
    public BrickColor getColor() {
        return color;
    }
}