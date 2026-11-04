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
    private static final int SIZE = 10;
    
    /** Speed of the ball */
    private final double speed;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;

    /**
     * Constructor for the Ball class.
     * 
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (up and away from paddle)
        this.dx = speed * (Math.random() > 0.5 ? 1 : -1);
        this.dy = -speed;
    }

    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position for the next frame.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }

    /**
     * Reverses the horizontal direction of the ball.
     */
    public void reverseX() {
        this.dx = -this.dx;
    }

    /**
     * Reverses the vertical direction of the ball.
     */
    public void reverseY() {
        this.dy = -this.dy;
    }

    /**
     * Sets the horizontal direction of the ball.
     * 
     * @param direction horizontal direction (-1.0 to 1.0)
     */
    public void setDirection(double direction) {
        // Normalize the direction to keep speed consistent
        double magnitude = Math.sqrt(dx * dx + dy * dy);
        this.dx = direction * magnitude;
    }

    /**
     * Resets the ball position to the center of the screen.
     * 
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity with random direction
        this.dx = speed * (Math.random() > 0.5 ? 1 : -1);
        this.dy = -speed;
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
    public int getSize() {
        return SIZE;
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
            return x < paddle.getX() + paddle.getWidth() &&
                   x + SIZE > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + SIZE > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + SIZE > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + SIZE > brick.getY();
        }
        return false;
    }
}