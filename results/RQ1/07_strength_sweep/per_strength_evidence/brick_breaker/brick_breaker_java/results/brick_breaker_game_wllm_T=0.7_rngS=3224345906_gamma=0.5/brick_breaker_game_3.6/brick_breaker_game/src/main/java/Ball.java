/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double vx;
    
    /** Y velocity of the ball. */
    private double vy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x Initial x coordinate of the ball.
     * @param y Initial y coordinate of the ball.
     * @param initialSpeed Initial speed of the ball.
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.vx = initialSpeed;
        this.vy = -initialSpeed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position.
     */
    public void move() {
        this.x += this.vx;
        this.y += this.vy;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     * This simulates bouncing off a vertical surface.
     */
    public void bounceX() {
        this.vx = -this.vx;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     * This simulates bouncing off a horizontal surface.
     */
    public void bounceY() {
        this.vy = -this.vy;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * 
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // If the distance is less than the ball's radius, they are intersecting
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the current x coordinate of the ball.
     * 
     * @return The x coordinate of the ball.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     * 
     * @return The y coordinate of the ball.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the x velocity of the ball.
     * 
     * @return The x velocity of the ball.
     */
    public double getVx() {
        return this.vx;
    }
    
    /**
     * Gets the y velocity of the ball.
     * 
     * @return The y velocity of the ball.
     */
    public double getVy() {
        return this.vy;
    }
    
    /**
     * Sets the x velocity of the ball.
     * 
     * @param vx The new x velocity.
     */
    public void setVx(double vx) {
        this.vx = vx;
    }
    
    /**
     * Sets the y velocity of the ball.
     * 
     * @param vy The new y velocity.
     */
    public void setVy(double vy) {
        this.vy = vy;
    }
}