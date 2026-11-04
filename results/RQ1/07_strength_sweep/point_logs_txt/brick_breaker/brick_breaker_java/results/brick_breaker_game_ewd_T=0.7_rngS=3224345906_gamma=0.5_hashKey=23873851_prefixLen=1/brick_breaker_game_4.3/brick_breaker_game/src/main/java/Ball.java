/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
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
    
    /** Width of the ball. */
    private static final int WIDTH = 10;
    
    /** Height of the ball. */
    private static final int HEIGHT = 10;
    
    /** Default speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at a given position.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        // Initialize velocity with random direction (but always upward)
        this.velocityX = SPEED * (Math.random() > 0.5 ? 1 : -1);
        this.velocityY = -SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing the appropriate velocity.
     */
    public void bounce() {
        velocityY = -velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface in the X direction.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Makes the ball bounce off a surface in the Y direction.
     */
    public void bounceY() {
        velocityY = -velocityY;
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
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simplified implementation for the basic structure.
     *
     * @param other the object to check intersection with
     * @return true if they intersect, false otherwise
     */
    public boolean intersects(Object other) {
        // Check if the other object is a Brick or Paddle
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + WIDTH > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + HEIGHT > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + WIDTH > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + HEIGHT > paddle.getY();
        }
        // For any other type, assume no intersection
        return false;
    }
}