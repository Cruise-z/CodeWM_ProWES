/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X velocity of the ball. */
    private double velocityX;
    
    /** Y velocity of the ball. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with initial speed.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upward
    }
    
    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position for the next frame.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing its Y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing its X velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the X velocity based on the angle.
     *
     * @param angle normalized angle value (-0.5 to 0.5)
     */
    public void setAngle(double angle) {
        // Map angle to a reasonable range for X velocity
        this.velocityX = angle * INITIAL_SPEED * 2;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * Uses a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Get the bounding box of the other object
        double otherLeft = other.getX();
        double otherRight = other.getX() + other.getWidth();
        double otherTop = other.getY();
        double otherBottom = other.getY() + other.getHeight();
        
        // Find the closest point on the rectangle to the ball
        double closestX = Math.max(otherLeft, Math.min(this.x, otherRight));
        double closestY = Math.max(otherTop, Math.min(this.y, otherBottom));
        
        // Calculate distance between ball center and closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // Check if the distance is less than or equal to the ball radius
        return (distanceX * distanceX + distanceY * distanceY) <= (RADIUS * RADIUS);
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the ball (diameter).
     *
     * @return width of the ball
     */
    public int getWidth() {
        return RADIUS * 2;
    }
    
    /**
     * Gets the height of the ball (diameter).
     *
     * @return height of the ball
     */
    public int getHeight() {
        return RADIUS * 2;
    }
}