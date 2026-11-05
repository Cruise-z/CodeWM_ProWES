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
        // Initialize with a random direction but ensure it's moving upwards
        this.vx = speed * (Math.random() > 0.5 ? 1 : -1);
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
     */
    public void bounceX() {
        vx = -vx;
    }
    
    /**
     * Bounce the ball off a surface by reversing the appropriate velocity component.
     */
    public void bounceY() {
        vy = -vy;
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
        // Reset velocity with a random direction but ensure it's moving upwards
        this.vx = INITIAL_BALL_SPEED * (Math.random() > 0.5 ? 1 : -1);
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
        
        double otherLeft = other.getX();
        double otherRight = other.getX() + other.getWidth();
        double otherTop = other.getY();
        double otherBottom = other.getY() + other.getHeight();
        
        // Calculate the closest point on the rectangle to the circle
        double closestX = Math.max(otherLeft, Math.min(x, otherRight));
        double closestY = Math.max(otherTop, Math.min(y, otherBottom));
        
        // Calculate the distance between the circle's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, an intersection occurs
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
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