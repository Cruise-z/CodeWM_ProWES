/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing logic.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Diameter of the ball. */
    private static final int SIZE = 20;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default velocity.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * In a full implementation, this would be called repeatedly in a game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the X velocity based on the angle.
     *
     * @param angle the angle to set (between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize the angle to be between -1 and 1
        angle = Math.max(-0.5, Math.min(0.5, angle));
        // Convert angle to velocity component
        dx = angle * SPEED * 2;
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
     * Checks if the ball intersects with another object.
     * This is a simplified intersection check for demonstration purposes.
     *
     * @param other the object to check intersection with
     * @return true if the objects intersect, false otherwise
     */
    public boolean intersects(Object other) {
        // This is a simplified implementation for demonstration
        // In a full implementation, this would check actual bounding boxes
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x >= paddle.getX() && 
                   x <= paddle.getX() + paddle.getWidth() &&
                   y >= paddle.getY() && 
                   y <= paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x >= brick.getX() && 
                   x <= brick.getX() + brick.getWidth() &&
                   y >= brick.getY() && 
                   y <= brick.getY() + brick.getHeight();
        }
        return false;
    }
}