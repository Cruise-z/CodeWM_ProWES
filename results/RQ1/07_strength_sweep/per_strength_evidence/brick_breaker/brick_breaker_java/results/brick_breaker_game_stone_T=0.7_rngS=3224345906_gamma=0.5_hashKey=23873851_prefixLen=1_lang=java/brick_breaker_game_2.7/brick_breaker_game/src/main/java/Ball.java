/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The x-component of the ball's velocity. */
    private double dx;
    
    /** The y-component of the ball's velocity. */
    private double dy;
    
    /** The radius of the ball. */
    private final double radius;
    
    /** The speed of the ball. */
    private final double speed;

    /**
     * Constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400.0; // Default x position (center of screen)
        this.y = 300.0; // Default y position (center of screen)
        this.dx = 2.0;  // Default horizontal velocity
        this.dy = -2.0; // Default vertical velocity (upward)
        this.radius = 10.0; // Default radius
        this.speed = 2.0; // Default speed
    }

    /**
     * Moves the ball by updating its position based on velocity.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     * The direction of bounce depends on which surface it hits.
     */
    public void bounce() {
        // Reverse vertical velocity for wall or paddle bounce
        this.dy = -this.dy;
    }

    /**
     * Checks if the ball intersects with another object.
     * This is a simplified collision detection method.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + this.radius > paddle.getX() &&
                    this.x - this.radius < paddle.getX() + paddle.getWidth() &&
                    this.y + this.radius > paddle.getY() &&
                    this.y - this.radius < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (!brick.isVisible()) {
                return false;
            }
            // Simplified rectangle intersection
            return (this.x + this.radius > brick.getX() &&
                    this.x - this.radius < brick.getX() + brick.getWidth() &&
                    this.y + this.radius > brick.getY() &&
                    this.y - this.radius < brick.getY() + brick.getHeight());
        }
        return false;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }
}