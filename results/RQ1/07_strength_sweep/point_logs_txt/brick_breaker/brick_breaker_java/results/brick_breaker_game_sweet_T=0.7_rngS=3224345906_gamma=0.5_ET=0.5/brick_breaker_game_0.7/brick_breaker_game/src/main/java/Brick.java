/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position, size, and destruction state.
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
    
    /** Flag indicating whether the brick is destroyed */
    private boolean destroyed;
    
    /** Constructor to initialize the brick at the specified position and size */
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /** 
     * Destroys the brick by setting its destroyed flag to true.
     * This method is called when the ball collides with the brick.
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
        return destroyed;
    }
    
    /** 
     * Gets the X coordinate of the brick.
     * 
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /** 
     * Gets the Y coordinate of the brick.
     * 
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /** 
     * Gets the width of the brick.
     * 
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /** 
     * Gets the height of the brick.
     * 
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}