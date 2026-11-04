/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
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
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 10;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocities.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }

    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Reverses the ball's horizontal velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Reverses the ball's vertical velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of 800px wide window
        this.y = 300; // Center of 600px high window
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }

    /**
     * Gets the current x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the size of the ball.
     *
     * @return size of the ball
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Checks if the ball intersects with another object (used for collision detection).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + SIZE > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + SIZE > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + SIZE > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + SIZE > paddle.getY();
        }
        return false;
    }
}