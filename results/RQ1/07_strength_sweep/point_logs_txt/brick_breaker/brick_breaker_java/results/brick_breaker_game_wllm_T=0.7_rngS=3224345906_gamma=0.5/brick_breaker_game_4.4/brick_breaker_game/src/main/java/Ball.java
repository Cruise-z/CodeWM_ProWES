/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Velocity in the X direction. */
    private double velocityX;
    
    /** Velocity in the Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x Initial x coordinate of the ball center.
     * @param y Initial y coordinate of the ball center.
     * @param initialSpeed Initial speed of the ball.
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed; // Start moving upward
    }
    
    /**
     * Move the ball based on its current velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Reverse the ball's horizontal velocity (bounce off walls).
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Reverse the ball's vertical velocity (bounce off surfaces).
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Get the current x coordinate of the ball center.
     * 
     * @return The x coordinate.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the current y coordinate of the ball center.
     * 
     * @return The y coordinate.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Set the x coordinate of the ball center.
     * 
     * @param x The new x coordinate.
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Set the y coordinate of the ball center.
     * 
     * @param y The new y coordinate.
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Get the velocity in the X direction.
     * 
     * @return The velocityX.
     */
    public double getVelocityX() {
        return velocityX;
    }
    
    /**
     * Get the velocity in the Y direction.
     * 
     * @return The velocityY.
     */
    public double getVelocityY() {
        return velocityY;
    }
    
    /**
     * Set the velocity in the X direction.
     * 
     * @param velocityX The new velocityX.
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Set the velocity in the Y direction.
     * 
     * @param velocityY The new velocityY.
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    
    /**
     * Get the radius of the ball.
     * 
     * @return The radius.
     */
    public int getRadius() {
        return RADIUS;
    }
}