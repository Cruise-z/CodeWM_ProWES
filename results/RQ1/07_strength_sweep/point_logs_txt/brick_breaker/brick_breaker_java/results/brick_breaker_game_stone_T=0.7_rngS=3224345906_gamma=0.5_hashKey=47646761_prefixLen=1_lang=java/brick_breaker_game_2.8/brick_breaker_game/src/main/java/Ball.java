/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private double velocityX;
    
    /** Vertical velocity of the ball */
    private double velocityY;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with initial velocity.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position in the game.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball horizontally.
     * Reverses the horizontal velocity.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Bounces the ball vertically.
     * Reverses the vertical velocity.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * Uses axis-aligned bounding box collision detection.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        return x < other.getX() + other.getWidth() &&
               x + SIZE > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + SIZE > other.getY();
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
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
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getVelocityX() {
        return velocityX;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getVelocityY() {
        return velocityY;
    }
    
    /**
     * Gets the speed of the ball.
     *
     * @return the speed
     */
    public double getSpeed() {
        return SPEED;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param velocityX the new horizontal velocity
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param velocityY the new vertical velocity
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
}