/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The x-component of the ball's velocity. */
    private double velocityX;
    
    /** The y-component of the ball's velocity. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default x-coordinate of the ball's position. */
    private static final int DEFAULT_X = 400;
    
    /** The default y-coordinate of the ball's position. */
    private static final int DEFAULT_Y = 300;
    
    /** The default x-component of the ball's velocity. */
    private static final int DEFAULT_VELOCITY_X = 2;
    
    /** The default y-component of the ball's velocity. */
    private static final int DEFAULT_VELOCITY_Y = -2;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball at the default position with default velocity.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.velocityX = DEFAULT_VELOCITY_X;
        this.velocityY = DEFAULT_VELOCITY_Y;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the x-coordinate of the ball's position
     * @param y the y-coordinate of the ball's position
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param velocityX the x-component of the ball's velocity
     * @param velocityY the y-component of the ball's velocity
     */
    public void setVelocity(double velocityX, double velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Gets the x-coordinate of the ball's position.
     *
     * @return the x-coordinate of the ball's position
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball's position.
     *
     * @return the y-coordinate of the ball's position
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
        return RADIUS;
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position for the next frame.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }

    /**
     * Changes the ball's horizontal velocity direction.
     * This simulates bouncing off a wall or paddle.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }

    /**
     * Changes the ball's vertical velocity direction.
     * This simulates bouncing off a wall or paddle.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }

    /**
     * Checks if the ball collides with another object.
     * This is a simple circle-to-rectangle collision detection.
     *
     * @param other the object to check collision with
     * @return true if there is a collision, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple collision detection between ball and paddle
            return (x + RADIUS >= paddle.getX() && 
                    x - RADIUS <= paddle.getX() + paddle.getWidth() &&
                    y + RADIUS >= paddle.getY() && 
                    y - RADIUS <= paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (!brick.isVisible()) {
                return false;
            }
            // Simple collision detection between ball and brick
            double closestX = Math.max(brick.getX(), Math.min(x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(y, brick.getY() + brick.getHeight()));
            
            double distanceX = x - closestX;
            double distanceY = y - closestY;
            
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (RADIUS * RADIUS);
        }
        return false;
    }
}