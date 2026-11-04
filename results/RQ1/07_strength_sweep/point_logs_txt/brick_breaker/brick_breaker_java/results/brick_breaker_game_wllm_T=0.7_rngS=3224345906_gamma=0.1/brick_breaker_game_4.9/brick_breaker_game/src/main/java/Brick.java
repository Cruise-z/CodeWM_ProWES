/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction.
 */
public class Brick {
    /** X coordinate of the brick's position. */
    private double x;
    
    /** Y coordinate of the brick's position. */
    private double y;
    
    /** Width of the brick. */
    private static final int BRICK_WIDTH = 80;
    
    /** Height of the brick. */
    private static final int BRICK_HEIGHT = 30;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position.
     *
     * @param x the initial x-coordinate of the brick
     * @param y the initial y-coordinate of the brick
     */
    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Marks the brick as destroyed.
     * This method sets the destroyed flag to true.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }
    
    /**
     * Getter method for the brick's x-coordinate.
     *
     * @return the x-coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Getter method for the brick's y-coordinate.
     *
     * @return the y-coordinate of the brick
     */
    public double getY() {
        return y;
    }
    
    /**
     * Getter method for the brick's width.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return BRICK_WIDTH;
    }
    
    /**
     * Getter method for the brick's height.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return BRICK_HEIGHT;
    }
}