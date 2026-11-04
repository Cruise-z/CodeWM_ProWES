/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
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
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     * 
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param initialSpeed the initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed; // Start moving upwards
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing the appropriate velocity component.
     * 
     * @param horizontal whether to reverse the horizontal velocity
     * @param vertical whether to reverse the vertical velocity
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            this.velocityX = -this.velocityX;
        }
        if (vertical) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Makes the ball bounce off a horizontal surface (e.g., ceiling or floor).
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Makes the ball bounce off a vertical surface (e.g., wall).
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Sets the direction of the ball based on a normalized value (-0.5 to 0.5).
     * 
     * @param direction the direction value to set
     */
    public void setDirection(double direction) {
        // Normalize direction to be between -1 and 1
        double normalizedDirection = Math.max(-1.0, Math.min(1.0, direction));
        // Adjust x velocity based on direction
        this.velocityX = normalizedDirection * SPEED;
    }
    
    /**
     * Resets the ball to the specified position.
     * 
     * @param x the new x coordinate
     * @param y the new y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial values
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
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection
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