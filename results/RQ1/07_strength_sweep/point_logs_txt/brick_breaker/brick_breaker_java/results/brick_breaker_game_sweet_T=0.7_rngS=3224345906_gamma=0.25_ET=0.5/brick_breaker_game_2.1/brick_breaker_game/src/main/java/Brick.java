/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the properties and behavior of individual bricks.
 */
public class Brick {
    /** X coordinate of the brick */
    private int x;
    
    /** Y coordinate of the brick */
    private int y;
    
    /** Width of the brick */
    private int width;
    
    /** Height of the brick */
    private int height;
    
    /** Flag indicating whether the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to create a brick with specified position and dimensions.
     * 
     * @param x      X coordinate of the brick
     * @param y      Y coordinate of the brick
     * @param width  Width of the brick
     * @param height Height of the brick
     */
    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /** 
     * Destroy the brick by marking it as destroyed.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /** 
     * Check if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }
    
    /** 
     * Get the current x coordinate of the brick.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Get the current y coordinate of the brick.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Get the width of the brick.
     * 
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /** 
     * Get the height of the brick.
     * 
     * @return height
     */
    public int getHeight() {
        return height;
    }
}