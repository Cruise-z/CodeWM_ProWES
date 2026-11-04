/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in x direction */
    private double velocityX;
    
    /** Velocity in y direction */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial speed */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        // Initialize velocity with random direction but fixed magnitude
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed;
    }
    
    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on its current velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param horizontal true if bouncing off a horizontal surface (left/right walls),
     *                   false if bouncing off a vertical surface (top/bottom walls or paddle)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            velocityX = -velocityX;
        } else {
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
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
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