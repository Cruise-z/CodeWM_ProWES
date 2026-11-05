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
        // Set initial velocity to move diagonally upwards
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
     * Bounce the ball off a surface.
     * 
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(direction)) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Reset the ball to the specified position.
     * 
     * @param x the X coordinate to reset to
     * @param y the Y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial values
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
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
        
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and the closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // Calculate the squared distance
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if the distance is less than or equal to the ball's radius
        return distanceSquared <= (BALL_RADIUS * BALL_RADIUS);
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
}