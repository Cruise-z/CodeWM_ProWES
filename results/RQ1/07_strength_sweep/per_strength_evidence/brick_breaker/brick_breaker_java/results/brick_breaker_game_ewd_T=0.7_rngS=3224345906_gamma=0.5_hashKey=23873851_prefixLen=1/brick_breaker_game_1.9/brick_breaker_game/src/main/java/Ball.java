/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity of the ball in the x direction. */
    private double velocityX;
    
    /** Velocity of the ball in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocities.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
     * Reverses the velocity in the specified direction.
     *
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(direction)) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     * Uses a simple circle-rectangle intersection check.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + BALL_RADIUS > paddle.getX() && 
                    this.x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + BALL_RADIUS > paddle.getY() && 
                    this.y - BALL_RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + BALL_RADIUS > brick.getX() && 
                    this.x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + BALL_RADIUS > brick.getY() && 
                    this.y - BALL_RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Resets the ball to its initial position.
     * Sets the ball back to the center of the screen with default velocities.
     */
    public void reset() {
        this.x = 400; // Assuming GAME_WIDTH is 800
        this.y = 300; // Assuming GAME_HEIGHT is 600
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}