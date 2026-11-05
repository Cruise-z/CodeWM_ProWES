/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Diameter of the ball */
    private static final int SIZE = 20;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /** Default angle for ball movement (in degrees) */
    private static final double DEFAULT_ANGLE = -45.0;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x the initial X coordinate of the ball
     * @param y the initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED * Math.cos(Math.toRadians(DEFAULT_ANGLE));
        this.dy = SPEED * Math.sin(Math.toRadians(DEFAULT_ANGLE));
    }

    /**
     * Moves the ball based on its current velocity.
     * This method should be called every frame/update cycle.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its vertical velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its horizontal velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Sets the angle of the ball's movement.
     * 
     * @param angle the new angle in degrees
     */
    public void setAngle(double angle) {
        dx = SPEED * Math.cos(Math.toRadians(angle));
        dy = SPEED * Math.sin(Math.toRadians(angle));
    }
    
    /**
     * Resets the ball to the center of the screen with default velocity.
     */
    public void reset() {
        x = 400; // Center of the window
        y = 300; // Center of the window
        dx = SPEED * Math.cos(Math.toRadians(DEFAULT_ANGLE));
        dy = SPEED * Math.sin(Math.toRadians(DEFAULT_ANGLE));
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (SIZE / 2) * (SIZE / 2);
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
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
    public int getSize() {
        return SIZE;
    }
}