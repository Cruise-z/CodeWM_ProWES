/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
 */
public class Brick {
    /** X coordinate of the brick */
    private double x;
    
    /** Y coordinate of the brick */
    private double y;
    
    /** Width of the brick */
    private final int width;
    
    /** Height of the brick */
    private final int height;
    
    /** Flag indicating if the brick is destroyed */
    private boolean destroyed;

    /**
     * Constructor for the Brick class.
     * 
     * @param x X coordinate of the brick
     * @param y Y coordinate of the brick
     * @param width width of the brick
     * @param height height of the brick
     */
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }

    /**
     * Destroys the brick.
     * Marks the brick as destroyed so it won't be rendered or processed further.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Gets the X coordinate of the brick.
     * 
     * @return X coordinate of the brick
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the brick.
     * 
     * @return Y coordinate of the brick
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the brick.
     * 
     * @return Width of the brick
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the brick.
     * 
     * @return Height of the brick
     */
    public int getHeight() {
        return height;
    }

    /**
     * Checks if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
}