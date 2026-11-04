/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private double x;
    
    /** Y coordinate of the brick's top-left corner. */
    private double y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /** Constructor initializes the brick at the specified position and size. */
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /** 
     * Destroys the brick.
     * After calling this method, the brick is considered destroyed
     * and should not be rendered or collide with the ball.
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
     * Gets the x coordinate of the brick.
     * 
     * @return x coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /** 
     * Gets the y coordinate of the brick.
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
}