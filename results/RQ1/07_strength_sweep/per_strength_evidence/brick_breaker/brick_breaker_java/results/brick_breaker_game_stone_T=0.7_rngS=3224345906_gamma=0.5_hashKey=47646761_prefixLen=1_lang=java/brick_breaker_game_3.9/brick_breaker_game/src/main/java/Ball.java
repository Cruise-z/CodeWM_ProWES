/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in X direction */
    private double velocityX;
    
    /** Velocity in Y direction */
    private double velocityY;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with zero velocity.
     *
     * @param x the initial X coordinate of the ball
     * @param y the initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = 0;
        this.velocityY = 0;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * In a real implementation, this would be called in the game loop.
     */
    public void move() {
        // Update position based on velocity
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * This method reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // In a real implementation, this would handle bouncing logic
        // For now, we'll keep it as a placeholder
    }
    
    /**
     * Checks if this ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return this.x < other.getX() + other.getWidth() &&
               this.x + SIZE > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + SIZE > other.getY();
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the velocity in X direction.
     *
     * @return the velocity in X direction
     */
    public double getVelocityX() {
        return velocityX;
    }
    
    /**
     * Gets the velocity in Y direction.
     *
     * @return the velocity in Y direction
     */
    public double getVelocityY() {
        return velocityY;
    }
    
    /**
     * Sets the velocity in X direction.
     *
     * @param velocityX the new velocity in X direction
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Sets the velocity in Y direction.
     *
     * @param velocityY the new velocity in Y direction
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
}