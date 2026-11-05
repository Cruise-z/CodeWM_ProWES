/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double velocityX;
    
    /** Y velocity of the ball. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with initial speed.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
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
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off a horizontal surface (like a wall or the top of the screen).
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Makes the ball bounce off a vertical surface (like a wall or the side of the screen).
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the direction of the ball after a collision.
     *
     * @param angle the angle adjustment (between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Adjust the X velocity based on the angle
        this.velocityX = angle * SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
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
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }
}