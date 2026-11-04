/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Velocity of the ball in the X direction. */
    private double velocityX;
    
    /** Velocity of the ball in the Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor to initialize the ball at the specified position with default speed.
     *
     * @param x the initial X coordinate of the ball
     * @param y the initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_SPEED);
    }
    
    /**
     * Constructor to initialize the ball at the specified position with specified speed.
     *
     * @param x the initial X coordinate of the ball
     * @param y the initial Y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction (for demonstration purposes)
        this.velocityX = speed;
        this.velocityY = -speed;
    }
    
    /**
     * Move the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Make the ball bounce off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(axis)) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Check if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the distance between the centers of the ball and the other object
        double dx = this.x - (other.getX() + other.getWidth() / 2.0);
        double dy = this.y - (other.getY() + other.getHeight() / 2.0);
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if the distance is less than the sum of the radii
        return distance < (BALL_RADIUS + Math.max(other.getWidth(), other.getHeight()) / 2.0);
    }
    
    /**
     * Reset the ball to a specified position.
     * 
     * @param x the X coordinate to reset to
     * @param y the Y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity with a random direction
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Get the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
    
    /**
     * Get the velocity of the ball in the X direction.
     *
     * @return the velocity in X direction
     */
    public double getVelocityX() {
        return this.velocityX;
    }
    
    /**
     * Get the velocity of the ball in the Y direction.
     *
     * @return the velocity in Y direction
     */
    public double getVelocityY() {
        return this.velocityY;
    }
}