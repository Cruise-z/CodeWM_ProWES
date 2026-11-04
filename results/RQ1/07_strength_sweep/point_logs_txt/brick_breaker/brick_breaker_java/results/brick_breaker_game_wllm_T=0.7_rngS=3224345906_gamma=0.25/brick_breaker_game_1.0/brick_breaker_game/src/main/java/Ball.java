/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in x direction */
    private double velocityX;
    
    /** Velocity in y direction */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at a given position with initial speed.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction but moving upwards
        this.velocityX = speed * (Math.random() > 0.5 ? 1 : -1);
        this.velocityY = -speed;
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     *
     * @param axis the axis to bounce on ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(axis)) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Resets the ball to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of window (assuming 800px width)
        this.y = 300; // Center of window (assuming 600px height)
        // Reset velocity with a random direction
        this.velocityX = INITIAL_BALL_SPEED * (Math.random() > 0.5 ? 1 : -1);
        this.velocityY = -INITIAL_BALL_SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x + BALL_RADIUS > paddle.getX() && 
                   this.x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + BALL_RADIUS > paddle.getY() && 
                   this.y - BALL_RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + BALL_RADIUS > brick.getX() && 
                   this.x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + BALL_RADIUS > brick.getY() && 
                   this.y - BALL_RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}