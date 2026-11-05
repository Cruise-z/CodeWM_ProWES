/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private double size;
    
    /** X component of the ball's velocity */
    private double speedX;
    
    /** Y component of the ball's velocity */
    private double speedY;
    
    /**
     * Constructs a new Ball with specified position and initial velocity.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param size   Size of the ball
     * @param speedX Initial X velocity
     * @param speedY Initial Y velocity
     */
    public Ball(double x, double y, double size, double speedX, double speedY) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speedX = speedX;
        this.speedY = speedY;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        speedY = -speedY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        speedX = -speedX;
    }
    
    /**
     * Checks if this ball intersects with another game object.
     *
     * @param other The other game object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple rectangle intersection check
        return x < other.getX() + other.getWidth() &&
               x + size > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + size > other.getY();
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return Size of the ball
     */
    public double getSize() {
        return size;
    }
    
    /**
     * Gets the X component of the ball's velocity.
     *
     * @return X velocity of the ball
     */
    public double getSpeedX() {
        return speedX;
    }
    
    /**
     * Gets the Y component of the ball's velocity.
     *
     * @return Y velocity of the ball
     */
    public double getSpeedY() {
        return speedY;
    }
    
    /**
     * Sets the X coordinate of the ball.
     *
     * @param x New X coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the Y coordinate of the ball.
     *
     * @param y New Y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Sets the X component of the ball's velocity.
     *
     * @param speedX New X velocity
     */
    public void setSpeedX(double speedX) {
        this.speedX = speedX;
    }
    
    /**
     * Sets the Y component of the ball's velocity.
     *
     * @param speedY New Y velocity
     */
    public void setSpeedY(double speedY) {
        this.speedY = speedY;
    }
    
    /**
     * Sets both X and Y components of the ball's velocity.
     *
     * @param speedX New X velocity
     * @param speedY New Y velocity
     */
    public void setSpeed(double speedX, double speedY) {
        this.speedX = speedX;
        this.speedY = speedY;
    }
}