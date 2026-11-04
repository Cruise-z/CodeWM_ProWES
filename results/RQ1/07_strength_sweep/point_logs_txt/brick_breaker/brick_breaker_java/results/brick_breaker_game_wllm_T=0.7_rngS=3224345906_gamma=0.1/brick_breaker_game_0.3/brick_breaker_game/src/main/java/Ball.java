/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double velocityX;
    
    /** Y velocity of the ball */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     * 
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upwards
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball horizontally (changes x velocity direction).
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Bounces the ball vertically (changes y velocity direction).
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the direction of the ball based on a normalized value (-0.5 to 0.5).
     * 
     * @param direction the direction value to set
     */
    public void setDirection(double direction) {
        // Normalize the direction to be within reasonable bounds
        if (direction < -0.5) direction = -0.5;
        if (direction > 0.5) direction = 0.5;
        
        // Set the x velocity based on direction, maintaining constant speed
        double angle = direction * Math.PI / 2; // Convert to angle
        this.velocityX = SPEED * Math.sin(angle);
        this.velocityY = -SPEED * Math.cos(angle); // Ensure upward movement
    }
    
    /**
     * Resets the ball to the center of the screen.
     * 
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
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
     * Gets the x coordinate of the ball.
     * 
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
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