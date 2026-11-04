/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity of the ball in the x direction. */
    private double velocityX;
    
    /** Velocity of the ball in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial speed. */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random direction, but always moving upward initially
        this.velocityX = speed;
        this.velocityY = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * In a real implementation, this would be called repeatedly in a game loop.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            velocityX = -velocityX;
        } else if ("y".equals(axis)) {
            velocityY = -velocityY;
        }
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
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
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}