/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in X direction */
    private double velocityX;
    
    /** Velocity in Y direction */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball */
    private static final double DEFAULT_SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x the initial X coordinate
     * @param y the initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the distance between the centers of the ball and the other object
        double centerX = this.x;
        double centerY = this.y;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        double dx = centerX - otherCenterX;
        double dy = centerY - otherCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if the distance is less than the sum of the radii
        return distance < (RADIUS + Math.max(other.getWidth(), other.getHeight()) / 2.0);
    }
    
    /**
     * Resets the ball to the specified position.
     *
     * @param x the X coordinate to reset to
     * @param y the Y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
}