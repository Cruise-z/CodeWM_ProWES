/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X component of the ball's velocity. */
    private double velocityX;
    
    /** Y component of the ball's velocity. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Speed of the ball. */
    private final double speed;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x Initial X coordinate of the ball.
     * @param y Initial Y coordinate of the ball.
     * @param speed Initial speed of the ball.
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upward
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a horizontal surface (like the top or bottom wall).
     * Reverses the Y velocity component.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Bounces the ball off a vertical surface (like the left or right wall).
     * Reverses the X velocity component.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the X component of the ball's velocity.
     * 
     * @param velocityX New X velocity value.
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Sets the Y component of the ball's velocity.
     * 
     * @param velocityY New Y velocity value.
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    
    /**
     * Gets the current X coordinate of the ball.
     * 
     * @return The X coordinate.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     * 
     * @return The Y coordinate.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     * 
     * @return The radius.
     */
    public int getRadius() {
        return RADIUS;
    }
    
    /**
     * Gets the current speed of the ball.
     * 
     * @return The speed.
     */
    public double getSpeed() {
        return this.speed;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * 
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Resets the ball's position to the specified coordinates.
     * 
     * @param x New X coordinate.
     * @param y New Y coordinate.
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed;
    }
}