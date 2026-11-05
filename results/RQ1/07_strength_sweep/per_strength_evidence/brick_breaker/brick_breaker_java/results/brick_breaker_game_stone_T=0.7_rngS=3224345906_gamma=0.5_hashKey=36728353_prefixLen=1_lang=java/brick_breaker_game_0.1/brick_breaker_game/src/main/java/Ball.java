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
    
    /** X velocity of the ball */
    private double xSpeed;
    
    /** Y velocity of the ball */
    private double ySpeed;
    
    /**
     * Constructs a new Ball with specified position and speed.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param size   Size of the ball
     * @param xSpeed Initial X velocity of the ball
     * @param ySpeed Initial Y velocity of the ball
     */
    public Ball(double x, double y, double size, double xSpeed, double ySpeed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += xSpeed;
        y += ySpeed;
    }
    
    /**
     * Bounces the ball off a surface in the X direction.
     */
    public void bounceX() {
        xSpeed = -xSpeed;
    }
    
    /**
     * Bounces the ball off a surface in the Y direction.
     */
    public void bounceY() {
        ySpeed = -ySpeed;
    }
    
    /**
     * Checks if this ball intersects with another object (brick or paddle).
     *
     * @param other The object to check intersection with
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
     * Gets the X velocity of the ball.
     *
     * @return X velocity of the ball
     */
    public double getXSpeed() {
        return xSpeed;
    }
    
    /**
     * Gets the Y velocity of the ball.
     *
     * @return Y velocity of the ball
     */
    public double getYSpeed() {
        return ySpeed;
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
     * Sets the speed of the ball.
     *
     * @param xSpeed New X velocity
     * @param ySpeed New Y velocity
     */
    public void setSpeed(double xSpeed, double ySpeed) {
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }
}