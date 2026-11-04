/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in X direction. */
    private double velocityX;
    
    /** Velocity in Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 3;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }

    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Changes the ball's vertical velocity direction.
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
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}