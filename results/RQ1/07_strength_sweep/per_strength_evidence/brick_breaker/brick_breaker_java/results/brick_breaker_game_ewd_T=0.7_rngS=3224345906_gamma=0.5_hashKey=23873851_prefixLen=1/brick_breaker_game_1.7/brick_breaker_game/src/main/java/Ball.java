/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing logic.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** Height of the game area. */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with the given speed.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random direction (for demonstration)
        this.dx = speed;
        this.dy = -speed;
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
     * Bounces the ball off surfaces.
     * Changes the direction of the ball based on the surface it hits.
     */
    public void bounce() {
        // In a full implementation, this would handle more complex bouncing
        // For now, we'll just change the vertical direction
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (x + RADIUS > brick.getX() && 
                   x - RADIUS < brick.getX() + brick.getWidth() &&
                   y + RADIUS > brick.getY() && 
                   y - RADIUS < brick.getY() + brick.getHeight());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (x + RADIUS > paddle.getX() && 
                   x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + RADIUS > paddle.getY() && 
                   y - RADIUS < paddle.getY() + paddle.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the current x velocity of the ball.
     *
     * @return x velocity of the ball
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the current y velocity of the ball.
     *
     * @return y velocity of the ball
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}