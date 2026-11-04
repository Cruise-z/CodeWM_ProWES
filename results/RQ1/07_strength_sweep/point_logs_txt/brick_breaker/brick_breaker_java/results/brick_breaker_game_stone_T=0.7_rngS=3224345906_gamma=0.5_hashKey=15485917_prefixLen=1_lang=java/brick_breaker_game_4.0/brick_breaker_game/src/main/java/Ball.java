/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The horizontal speed of the ball. */
    private double speedX;
    
    /** The vertical speed of the ball. */
    private double speedY;
    
    /** The default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructor initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = 10.0;  // Default radius
        this.speedX = DEFAULT_SPEED;  // Default horizontal speed
        this.speedY = DEFAULT_SPEED;  // Default vertical speed
    }

    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its speed.
     */
    public void bounce() {
        this.speedX = -this.speedX;
        this.speedY = -this.speedY;
    }

    /**
     * Checks if this ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x + this.radius > paddle.getX() &&
                   this.x - this.radius < paddle.getX() + paddle.getWidth() &&
                   this.y + this.radius > paddle.getY() &&
                   this.y - this.radius < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (!brick.isVisible()) {
                return false;
            }
            // Simple rectangle intersection logic
            return this.x + this.radius > brick.getX() &&
                   this.x - this.radius < brick.getX() + brick.getWidth() &&
                   this.y + this.radius > brick.getY() &&
                   this.y - this.radius < brick.getY() + brick.getHeight();
        }
        return false;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public double getRadius() {
        return this.radius;
    }
}