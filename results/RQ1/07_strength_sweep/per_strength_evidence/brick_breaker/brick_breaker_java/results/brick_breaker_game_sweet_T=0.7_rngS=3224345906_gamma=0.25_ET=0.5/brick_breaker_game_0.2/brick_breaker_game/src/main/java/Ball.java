/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double velocityX;
    
    /** Y velocity of the ball */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param initialSpeed initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        // Set initial velocity direction (moving upwards and to the right)
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed;
    }
    
    /**
     * Moves the ball based on its current position and velocity.
     * This method should be called in the game loop to update the ball's position.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param horizontal true if bounce is horizontal (wall or brick), false if vertical (paddle or ceiling/floor)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            velocityX = -velocityX;
        } else {
            velocityY = -velocityY;
        }
    }
    
    /**
     * Checks if the ball collides with another object.
     * 
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + BALL_RADIUS >= brick.getX() && 
                   x - BALL_RADIUS <= brick.getX() + brick.getWidth() &&
                   y + BALL_RADIUS >= brick.getY() && 
                   y - BALL_RADIUS <= brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + BALL_RADIUS >= paddle.getX() && 
                   x - BALL_RADIUS <= paddle.getX() + paddle.getWidth() &&
                   y + BALL_RADIUS >= paddle.getY() && 
                   y - BALL_RADIUS <= paddle.getY() + paddle.getHeight();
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