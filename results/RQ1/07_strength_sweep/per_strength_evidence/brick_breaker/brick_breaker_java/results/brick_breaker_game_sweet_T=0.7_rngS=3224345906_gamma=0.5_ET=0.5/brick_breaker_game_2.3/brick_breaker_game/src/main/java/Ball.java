/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double vx;
    
    /** Y velocity of the ball */
    private double vy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial velocity.
     * 
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction but with the given speed
        this.vx = speed;
        this.vy = -speed;
    }
    
    /**
     * Move the ball based on its current velocity.
     * This updates the ball's position.
     */
    public void move() {
        x += vx;
        y += vy;
    }
    
    /**
     * Bounce the ball off a surface by reversing the appropriate velocity component.
     * 
     * @param horizontal whether to reverse the horizontal velocity (x-axis)
     * @param vertical whether to reverse the vertical velocity (y-axis)
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            vx = -vx;
        }
        if (vertical) {
            vy = -vy;
        }
    }
    
    /**
     * Bounce the ball off the x-axis (horizontal surface).
     */
    public void bounceX() {
        bounce(true, false);
    }
    
    /**
     * Bounce the ball off the y-axis (vertical surface).
     */
    public void bounceY() {
        bounce(false, true);
    }
    
    /**
     * Reset the ball's position to the center of the game area.
     * 
     * @param x the new x coordinate
     * @param y the new y coordinate
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial values
        this.vx = INITIAL_BALL_SPEED;
        this.vy = -INITIAL_BALL_SPEED;
    }
    
    /**
     * Check if the ball collides with another object (paddle or brick).
     * 
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // Calculate the distance squared
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // If the distance squared is less than or equal to the radius squared, there's a collision
        return distanceSquared <= (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Get the x coordinate of the ball.
     * 
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     * 
     * @return the y coordinate
     */
    public double getY() {
        return y;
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