/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed of the ball */
    private final double speed;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with the given speed.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     * @param speed the speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (upward)
        this.dx = speed * 0.5;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the x component of the velocity.
     *
     * @param angle the angle to set (between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize the angle to be between -0.5 and 0.5
        if (angle < -0.5) angle = -0.5;
        if (angle > 0.5) angle = 0.5;
        
        // Update x velocity based on angle while maintaining speed
        this.dx = angle * this.speed;
    }
    
    /**
     * Resets the ball to the specified position.
     *
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial state
        this.dx = this.speed * 0.5;
        this.dy = -this.speed;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return this.x < other.getX() + other.getWidth() &&
               this.x + SIZE > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + SIZE > other.getY();
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return the width (same as size)
     */
    public int getWidth() {
        return SIZE;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height (same as size)
     */
    public int getHeight() {
        return SIZE;
    }
}