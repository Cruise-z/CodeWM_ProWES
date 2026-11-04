/**
 * Brick class represents a brick in the Brick Breaker game that can be destroyed.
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
    
    /** Constructor initializes the brick at the specified position with given dimensions. */
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /** Destroys the brick by marking it as destroyed. */
    public void destroy() {
        this.destroyed = true;
    }
    
    /** Checks if the brick has been destroyed. */
    public boolean isDestroyed() {
        return this.destroyed;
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
}