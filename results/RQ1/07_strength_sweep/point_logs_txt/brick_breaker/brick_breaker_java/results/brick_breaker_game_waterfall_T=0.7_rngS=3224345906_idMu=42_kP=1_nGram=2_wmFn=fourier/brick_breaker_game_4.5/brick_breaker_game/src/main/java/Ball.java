/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor initializes the ball at the specified position with initial velocity.
     *
     * @param x X coordinate of the ball's starting position
     * @param y Y coordinate of the ball's starting position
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
     * @param hitPosition normalized position where the ball hits the paddle (0.0 to 1.0)
     */
    public void setDirection(double hitPosition) {
        // Calculate angle based on hit position
        // -1.0 to 1.0 range for horizontal direction
        double angle = (hitPosition - 0.5) * 2.0;
        // Adjust speed to maintain consistent overall speed
        double speed = Math.sqrt(dx * dx + dy * dy);
        dx = angle * speed;
        // Ensure the ball moves upwards after hitting the paddle
        if (dy > 0) {
            dy = -Math.abs(dy);
        }
    }
    
    /**
     * Checks if the ball intersects with a given brick.
     *
     * @param brick the brick to check intersection with
     * @return true if the ball intersects with the brick, false otherwise
     */
    public boolean intersects(Brick brick) {
        if (brick == null) {
            return false;
        }
        
        // Get brick boundaries
        int brickLeft = brick.getX();
        int brickRight = brick.getX() + brick.getWidth();
        int brickTop = brick.getY();
        int brickBottom = brick.getY() + brick.getHeight();
        
        // Get ball boundaries
        double ballLeft = x - SIZE / 2.0;
        double ballRight = x + SIZE / 2.0;
        double ballTop = y - SIZE / 2.0;
        double ballBottom = y + SIZE / 2.0;
        
        // Check for intersection
        return ballRight > brickLeft && 
               ballLeft < brickRight && 
               ballBottom > brickTop && 
               ballTop < brickBottom;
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
}