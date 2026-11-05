/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Diameter of the ball. */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball horizontally.
     * Reverses the horizontal velocity.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }

    /**
     * Bounces the ball vertically.
     * Reverses the vertical velocity.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }

    /**
     * Resets the ball to the center of the game area.
     * Resets the ball's position and velocity.
     */
    public void resetPosition() {
        this.x = 400; // Center of 800px wide game area
        this.y = 300; // Center of 600px high game area
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }

    /**
     * Gets the current X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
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
     * Checks if the ball intersects with another object.
     * This method determines if the ball collides with a brick or paddle.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + SIZE > brick.getX() && 
                   this.x < brick.getX() + brick.getWidth() &&
                   this.y + SIZE > brick.getY() && 
                   this.y < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x + SIZE > paddle.getX() && 
                   this.x < paddle.getX() + paddle.getWidth() &&
                   this.y + SIZE > paddle.getY() && 
                   this.y < paddle.getY() + paddle.getHeight();
        }
        return false;
    }
}