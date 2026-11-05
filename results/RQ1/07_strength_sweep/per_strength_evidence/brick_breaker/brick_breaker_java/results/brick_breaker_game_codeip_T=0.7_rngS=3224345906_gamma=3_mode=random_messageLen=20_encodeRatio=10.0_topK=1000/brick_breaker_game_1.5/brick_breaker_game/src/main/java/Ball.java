/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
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
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball */
    private double speed;
    
    /**
     * Constructor to initialize the ball at a given position with initial speed.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param initialSpeed initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.speed = initialSpeed;
        // Initialize with a random direction (for demonstration purposes)
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing appropriate velocity components.
     */
    public void bounce() {
        // Reverse the y velocity to simulate a bounce
        this.velocityY = -this.velocityY;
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
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the x coordinate of the ball.
     * 
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the ball.
     * 
     * @param x new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the ball.
     * 
     * @param y new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Gets the current speed of the ball.
     * 
     * @return speed of the ball
     */
    public double getSpeed() {
        return speed;
    }
    
    /**
     * Sets the speed of the ball.
     * 
     * @param speed new speed value
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}