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
    
    /** Speed of the ball */
    private static final double BALL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x the x-coordinate of the ball's center
     * @param y the y-coordinate of the ball's center
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upwards
    }
    
    /**
     * Updates the ball's position based on its velocity.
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
            velocityX *= -1; // Reverse horizontal direction
        } else {
            velocityY *= -1; // Reverse vertical direction
        }
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball's center and closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // Calculate the distance squared (to avoid sqrt calculation)
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // If distance squared is less than radius squared, they intersect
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