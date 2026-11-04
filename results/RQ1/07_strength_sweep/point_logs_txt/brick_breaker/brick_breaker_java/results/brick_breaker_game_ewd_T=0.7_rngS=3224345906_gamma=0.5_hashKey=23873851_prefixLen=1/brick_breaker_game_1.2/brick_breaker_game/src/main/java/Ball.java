/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing physics.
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
    private final double speed;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a given speed.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (angle in radians)
        double angle = Math.random() * Math.PI * 2;
        this.velocityX = Math.cos(angle) * speed;
        this.velocityY = Math.sin(angle) * speed;
    }
    
    /**
     * Moves the ball by updating its position based on velocity.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Sets the direction of the ball based on an angle in radians.
     *
     * @param angle the angle in radians
     */
    public void setDirection(double angle) {
        this.velocityX = Math.cos(angle) * this.speed;
        this.velocityY = Math.sin(angle) * this.speed;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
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
     * Gets the current x coordinate of the ball.
     *
     * @return the x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return the y coordinate of the ball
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