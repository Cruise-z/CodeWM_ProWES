/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement of the ball and its bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in X direction. */
    private double velocityX;
    
    /** Velocity in Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor to initialize the ball at a given position with default speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_SPEED);
    }
    
    /**
     * Constructor to initialize the ball at a given position with specified speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction, but always moving upwards initially
        this.velocityX = speed * (Math.random() > 0.5 ? 1 : -1);
        this.velocityY = -speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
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
     * Checks if the ball intersects with another object (paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Resets the ball to a given position.
     * 
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity with random direction
        this.velocityX = DEFAULT_SPEED * (Math.random() > 0.5 ? 1 : -1);
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}