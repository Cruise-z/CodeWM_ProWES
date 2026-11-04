/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X component of the ball's velocity. */
    private double dx;
    
    /** Y component of the ball's velocity. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /**
     * Constructor to initialize the ball at the specified position with initial velocity.
     *
     * @param x The initial x coordinate of the ball center.
     * @param y The initial y coordinate of the ball center.
     * @param initialSpeed The initial speed of the ball.
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.dx = initialSpeed;
        this.dy = -initialSpeed; // Start moving upward
    }
    
    /**
     * Updates the ball's position based on its velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the ball's direction when it collides with a surface.
     * This method modifies the ball's velocity components.
     */
    public void bounce() {
        // For a basic bounce, we just reverse the relevant velocity component
        // In a more complex implementation, this could be more sophisticated
        dy = -dy;
    }
    
    /**
     * Checks if the ball collides with another object (brick or paddle).
     *
     * @param other The object to check collision with.
     * @return true if the ball collides with the object, false otherwise.
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + RADIUS > brick.getX() && 
                   x - RADIUS < brick.getX() + brick.getWidth() &&
                   y + RADIUS > brick.getY() && 
                   y - RADIUS < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + RADIUS > paddle.getX() - paddle.getWidth()/2 && 
                   x - RADIUS < paddle.getX() + paddle.getWidth()/2 &&
                   y + RADIUS > paddle.getY() - paddle.getHeight()/2 && 
                   y - RADIUS < paddle.getY() + paddle.getHeight()/2;
        }
        return false;
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return The x coordinate of the ball.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return The y coordinate of the ball.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the current x velocity of the ball.
     *
     * @return The x velocity of the ball.
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the current y velocity of the ball.
     *
     * @return The y velocity of the ball.
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx The new x velocity.
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy The new y velocity.
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Sets the x coordinate of the ball.
     *
     * @param x The new x coordinate.
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball.
     *
     * @param y The new y coordinate.
     */
    public void setY(double y) {
        this.y = y;
    }
}