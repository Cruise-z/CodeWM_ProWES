/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position, dimensions, and destruction.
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
    
    /** Color of the brick */
    private String color;
    
    /** Indicates if the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * 
     * @param x      X coordinate of the brick
     * @param y      Y coordinate of the brick
     * @param width  Width of the brick
     * @param height Height of the brick
     * @param color  Color of the brick
     */
    public Brick(int x, int y, int width, int height, String color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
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
     * Checks if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }
    
    /**
     * Gets the X coordinate of the brick.
     * 
     * @return X coordinate of the brick
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     * 
     * @return Y coordinate of the brick
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     * 
     * @return Width of the brick
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the brick.
     * 
     * @return Height of the brick
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Gets the color of the brick.
     * 
     * @return Color of the brick
     */
    public String getColor() {
        return this.color;
    }
}