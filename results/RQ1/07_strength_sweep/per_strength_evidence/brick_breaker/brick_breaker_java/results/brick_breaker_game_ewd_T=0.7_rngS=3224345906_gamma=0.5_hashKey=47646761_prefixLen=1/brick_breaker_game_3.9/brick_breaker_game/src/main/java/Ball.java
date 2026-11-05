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
    
    /** Default speed of the ball */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position in the game world.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Makes the ball bounce off surfaces.
     * Reverses the appropriate velocity component(s) based on the surface hit.
     */
    public void bounce() {
        // In a more complex implementation, this might determine which side was hit
        // For now, we'll just reverse the Y velocity to simulate bouncing
        this.velocityY = -this.velocityY;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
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
     * @return the velocityX
     */
    public double getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the velocity in Y direction.
     *
     * @return the velocityY
     */
    public double getVelocityY() {
        return velocityY;
    }

    /**
     * Sets the velocity in X direction.
     *
     * @param velocityX the new velocityX
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }

    /**
     * Sets the velocity in Y direction.
     *
     * @param velocityY the new velocityY
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }

    /**
     * Checks if this ball intersects with another object (like a paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return this.x < other.getX() + other.getWidth() &&
               this.x + this.SIZE > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + this.SIZE > other.getY();
    }
}