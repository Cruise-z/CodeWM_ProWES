/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private static final int SPEED = 3;
    
    /** Default angle of the ball's movement (in radians). */
    private static final double DEFAULT_ANGLE = Math.PI / 4;

    /**
     * Constructor initializes the ball with given position and default properties.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.radius = 10;
        this.dx = SPEED * Math.cos(DEFAULT_ANGLE);
        this.dy = -SPEED * Math.sin(DEFAULT_ANGLE);
    }

    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball off a horizontal surface (e.g., ceiling or floor).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }

    /**
     * Bounces the ball off a vertical surface (e.g., walls).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }

    /**
     * Sets the angle of the ball's movement.
     *
     * @param angle the new angle in radians
     */
    public void setAngle(double angle) {
        this.dx = SPEED * Math.cos(angle);
        this.dy = -SPEED * Math.sin(angle);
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
            return (this.x + this.radius > paddle.getX() && 
                    this.x - this.radius < paddle.getX() + paddle.getWidth() &&
                    this.y + this.radius > paddle.getY() && 
                    this.y - this.radius < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + this.radius > brick.getX() && 
                    this.x - this.radius < brick.getX() + brick.getWidth() &&
                    this.y + this.radius > brick.getY() && 
                    this.y - this.radius < brick.getY() + brick.getHeight());
        }
        return false;
    }

    /**
     * Resets the ball to its starting position.
     */
    public void reset() {
        this.x = 400; // Assuming window width is 800
        this.y = 300; // Assuming window height is 600
        this.dx = SPEED * Math.cos(DEFAULT_ANGLE);
        this.dy = -SPEED * Math.sin(DEFAULT_ANGLE);
    }

    /**
     * Gets the current X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return radius;
    }
}