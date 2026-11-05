/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in the X direction. */
    private double velocityX;
    
    /** Velocity in the Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor initializes the ball at the specified position with default velocity.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     * This simulates bouncing off a vertical wall or paddle.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     * This simulates bouncing off a horizontal wall or paddle.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + RADIUS > paddle.getX() && 
                    this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + RADIUS > paddle.getY() && 
                    this.y - RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + RADIUS > brick.getX() && 
                    this.x - RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + RADIUS > brick.getY() && 
                    this.y - RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     * Used when the ball falls below the paddle.
     */
    public void resetPosition() {
        this.x = 400; // Center of the window
        this.y = 300; // Center of the window
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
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
        return RADIUS;
    }
}