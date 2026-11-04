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
    private double width;
    
    /** Height of the brick */
    private double height;
    
    /** Whether the brick is destroyed */
    private boolean destroyed;
    
    /** Constructor to initialize the brick */
    public Brick(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /** Destroy the brick */
    public void destroy() {
        this.destroyed = true;
    }
    
    /** Check if the brick is destroyed */
    public boolean isDestroyed() {
        return this.destroyed;
    }
    
    /** Get the X coordinate of the brick */
    public double getX() {
        return this.x;
    }
    
    /** Get the Y coordinate of the brick */
    public double getY() {
        return this.y;
    }
    
    /** Get the width of the brick */
    public double getWidth() {
        return this.width;
    }
    
    /** Get the height of the brick */
    public double getHeight() {
        return this.height;
    }
}