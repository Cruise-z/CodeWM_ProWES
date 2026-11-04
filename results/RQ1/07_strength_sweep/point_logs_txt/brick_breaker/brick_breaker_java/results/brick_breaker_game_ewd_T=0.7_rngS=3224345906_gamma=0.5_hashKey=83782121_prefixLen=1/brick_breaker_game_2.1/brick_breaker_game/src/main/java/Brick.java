/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the state and behavior of individual bricks.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private static final double WIDTH = 75.0;
    
    /** The height of the brick. */
    private static final double HEIGHT = 20.0;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Default constructor initializes the brick at a specific position.
     */
    public Brick() {
        this.x = 0.0;
        this.y = 0.0;
        this.destroyed = false;
    }
    
    /**
     * Constructor that initializes the brick at a specific position.
     *
     * @param x the x-coordinate of the brick's position
     * @param y the y-coordinate of the brick's position
     */
    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * This method is called when the ball collides with the brick.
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
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public double getWidth() {
        return this.WIDTH;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return this.HEIGHT;
    }
}