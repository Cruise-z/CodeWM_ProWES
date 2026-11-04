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
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * 
     * @param angle the angle to set (normalized between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize angle to prevent extreme angles
        if (angle > 0.5) angle = 0.5;
        if (angle < -0.5) angle = -0.5;
        
        // Calculate new velocities based on angle
        // We maintain constant speed but change direction
        double totalSpeed = Math.sqrt(velocityX * velocityX + velocityY * velocityY);
        this.velocityX = angle * totalSpeed * 2; // Scale angle to affect horizontal speed
        this.velocityY = -Math.sqrt(totalSpeed * totalSpeed - velocityX * velocityX); // Keep vertical speed positive
    }
    
    /**
     * Checks if the ball intersects with another object.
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