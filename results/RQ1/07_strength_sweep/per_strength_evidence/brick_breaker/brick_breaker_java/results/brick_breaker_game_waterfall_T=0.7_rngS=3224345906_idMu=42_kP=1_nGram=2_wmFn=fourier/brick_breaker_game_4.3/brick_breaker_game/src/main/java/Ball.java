/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Size of the ball (assuming it's square). */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor initializes the ball at the specified position with initial velocity.
     *
     * @param x Initial X coordinate of the ball
     * @param y Initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball either horizontally or vertically.
     *
     * @param horizontal true for horizontal bounce, false for vertical bounce
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            dx = -dx;
        } else {
            dy = -dy;
        }
    }
    
    /**
     * Sets the direction of the ball based on where it hits the paddle.
     *
     * @param hitPosition normalized position where ball hits paddle (0.0 to 1.0)
     */
    public void setDirection(double hitPosition) {
        // Adjust the horizontal velocity based on where the ball hits the paddle
        // Range from -4 to 4 (adjustable for desired angle)
        double maxAngle = 4.0;
        dx = (hitPosition - 0.5) * maxAngle;
    }
    
    /**
     * Checks if the ball intersects with a given brick.
     *
     * @param brick the brick to check intersection with
     * @return true if the ball intersects with the brick, false otherwise
     */
    public boolean intersects(Brick brick) {
        return x < brick.getX() + brick.getWidth() &&
               x + SIZE > brick.getX() &&
               y < brick.getY() + brick.getHeight() &&
               y + SIZE > brick.getY();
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
     * @return Size of the ball
     */
    public int getSize() {
        return SIZE;
    }
}