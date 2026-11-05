/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction logic.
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
    
    /** Destroys the brick. */
    public void destroy() {
        this.destroyed = true;
    }
    
    /** Gets the x coordinate of the brick. */
    public double getX() {
        return x;
    }
    
    /** Gets the y coordinate of the brick. */
    public double getY() {
        return y;
    }
    
    /** Gets the width of the brick. */
    public int getWidth() {
        return width;
    }
    
    /** Gets the height of the brick. */
    public int getHeight() {
        return height;
    }
    
    /** Checks if the brick is destroyed. */
    public boolean isDestroyed() {
        return destroyed;
    }
}