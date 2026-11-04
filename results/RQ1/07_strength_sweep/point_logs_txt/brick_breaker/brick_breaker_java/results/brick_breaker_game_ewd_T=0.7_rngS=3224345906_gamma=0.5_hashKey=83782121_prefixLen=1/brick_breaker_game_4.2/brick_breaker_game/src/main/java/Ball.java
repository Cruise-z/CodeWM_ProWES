/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing mechanics.
 */
public class Ball {
    /** The x-coordinate of the ball's center. */
    private double x;
    
    /** The y-coordinate of the ball's center. */
    private double y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The speed of the ball. */
    private double speed;
    
    /** The horizontal velocity of the ball. */
    private double dx;
    
    /** The vertical velocity of the ball. */
    private double dy;
    
    /** The default ball radius. */
    private static final int DEFAULT_RADIUS = 10;
    
    /** The default ball speed. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x      the initial x-coordinate of the ball
     * @param y      the initial y-coordinate of the ball
     * @param radius the radius of the ball
     * @param speed  the speed of the ball
     */
    public Ball(int x, int y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Initialize velocity with random direction
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Handles bouncing off walls and ceiling.
     * Changes the ball's direction when it hits the boundaries.
     */
    public void bounce() {
        // Bounce off left and right walls
        if (x - radius <= 0 || x + radius >= 600) {
            dx = -dx;
        }
        
        // Bounce off the ceiling
        if (y - radius <= 0) {
            dy = -dy;
        }
        
        // If ball goes below the paddle, reset position (simple game over condition)
        if (y + radius > 600) {
            resetPosition();
        }
    }
    
    /**
     * Resets the ball to its initial position.
     */
    private void resetPosition() {
        x = 300;
        y = 300;
        dx = speed;
        dy = -speed;
    }
    
    /**
     * Checks if the ball intersects with another object (like a brick or paddle).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (x + radius > brick.getX() && 
                    x - radius < brick.getX() + brick.getWidth() &&
                    y + radius > brick.getY() && 
                    y - radius < brick.getY() + brick.getHeight());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (x + radius > paddle.getX() && 
                    x - radius < paddle.getX() + paddle.getWidth() &&
                    y + radius > paddle.getY() && 
                    y - radius < paddle.getY() + paddle.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return radius;
    }
}