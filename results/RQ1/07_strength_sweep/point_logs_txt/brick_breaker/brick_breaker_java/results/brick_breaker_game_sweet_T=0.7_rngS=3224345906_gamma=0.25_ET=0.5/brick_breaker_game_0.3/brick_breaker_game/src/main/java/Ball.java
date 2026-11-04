/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at a given position with initial velocity.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction (for simplicity, we'll use a fixed direction)
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     * This method should be called to update the ball's position each frame.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the ball's direction based on the surface it hits.
     *
     * @param direction the direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            this.dx = -this.dx;
        } else if ("vertical".equals(direction)) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball collides with another object (paddle or brick).
     *
     * @param other the object to check collision with
     * @return true if there is a collision, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + BALL_RADIUS >= paddle.getX() && 
                    this.x - BALL_RADIUS <= paddle.getX() + paddle.getWidth() &&
                    this.y + BALL_RADIUS >= paddle.getY() && 
                    this.y - BALL_RADIUS <= paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle collision detection
            return (this.x + BALL_RADIUS >= brick.getX() && 
                    this.x - BALL_RADIUS <= brick.getX() + brick.getWidth() &&
                    this.y + BALL_RADIUS >= brick.getY() && 
                    this.y - BALL_RADIUS <= brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}