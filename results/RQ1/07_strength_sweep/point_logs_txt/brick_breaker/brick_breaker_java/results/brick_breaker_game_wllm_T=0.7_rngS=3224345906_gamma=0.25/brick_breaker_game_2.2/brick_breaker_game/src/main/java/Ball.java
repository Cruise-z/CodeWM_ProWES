/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private final double size;
    
    /** X velocity of the ball. */
    private double velocityX;
    
    /** Y velocity of the ball. */
    private double velocityY;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /** Angle of the ball's movement in radians. */
    private double angle;
    
    /** Default angle when ball is reset. */
    private static final double DEFAULT_ANGLE = -Math.PI / 4;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.size = 10;
        this.angle = DEFAULT_ANGLE;
        this.velocityX = SPEED * Math.cos(angle);
        this.velocityY = SPEED * Math.sin(angle);
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing the X velocity.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Sets the angle of the ball's movement.
     * 
     * @param angle the new angle in radians
     */
    public void setAngle(double angle) {
        this.angle = angle;
        this.velocityX = SPEED * Math.cos(angle);
        this.velocityY = SPEED * Math.sin(angle);
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + size / 2 > paddle.getX() && 
                   x - size / 2 < paddle.getX() + paddle.getWidth() &&
                   y + size / 2 > paddle.getY() && 
                   y - size / 2 < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + size / 2 > brick.getX() && 
                   x - size / 2 < brick.getX() + brick.getWidth() &&
                   y + size / 2 > brick.getY() && 
                   y - size / 2 < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the current X coordinate of the ball.
     * 
     * @return X coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     * 
     * @return Y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     * 
     * @return size of the ball
     */
    public double getSize() {
        return size;
    }
}