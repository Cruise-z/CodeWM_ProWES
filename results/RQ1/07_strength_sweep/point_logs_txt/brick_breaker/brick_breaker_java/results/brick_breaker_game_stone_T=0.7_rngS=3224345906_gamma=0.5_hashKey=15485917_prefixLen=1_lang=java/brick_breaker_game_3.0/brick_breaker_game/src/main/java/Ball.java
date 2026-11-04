/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private double size;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default size of the ball. */
    private static final double DEFAULT_SIZE = 10.0;
    
    /** Default horizontal speed of the ball. */
    private static final double DEFAULT_DX = 3.0;
    
    /** Default vertical speed of the ball. */
    private static final double DEFAULT_DY = 3.0;
    
    /**
     * Constructor initializes the ball with given position and velocity.
     *
     * @param x      X coordinate of the ball's center
     * @param y      Y coordinate of the ball's center
     * @param dx     Horizontal velocity
     * @param dy     Vertical velocity
     */
    public Ball(double x, double y, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = DEFAULT_SIZE;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce horizontally (change horizontal direction).
     */
    public void bounceHorizontal() {
        dx = -dx;
    }
    
    /**
     * Makes the ball bounce vertically (change vertical direction).
     */
    public void bounceVertical() {
        dy = -dy;
    }
    
    /**
     * Sets the direction of the ball.
     *
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     */
    public void setDirection(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Resets the ball to the specified position.
     *
     * @param x X coordinate to reset to
     * @param y Y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }
    
    /**
     * Checks if the ball intersects with another object (e.g., paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (size / 2) * (size / 2);
    }
    
    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public double getSize() {
        return size;
    }
}