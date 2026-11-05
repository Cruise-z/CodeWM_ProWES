/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction logic.
 */
public class Brick {
    /** X coordinate of the brick */
    private double x;
    
    /** Y coordinate of the brick */
    private double y;
    
    /** Width of the brick */
    private int width;
    
    /** Height of the brick */
    private int height;
    
    /** Indicates if the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick at a given position with specified dimensions.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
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
     * Destroys the brick by marking it as destroyed.
     * This method is called when the ball hits the brick.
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
     * Gets the x coordinate of the brick.
     * 
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     * 
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     * 
     * @return brick width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     * 
     * @return brick height
     */
    public int getHeight() {
        return height;
    }
}