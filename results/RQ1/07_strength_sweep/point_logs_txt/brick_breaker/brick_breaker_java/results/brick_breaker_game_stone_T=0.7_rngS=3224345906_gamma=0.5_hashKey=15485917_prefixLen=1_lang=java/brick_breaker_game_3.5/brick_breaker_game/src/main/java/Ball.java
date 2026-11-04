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
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int SPEED = 3;

    /**
     * Constructor initializes the ball at the specified position with default velocity.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }

    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Makes the ball bounce off surfaces.
     *
     * @param horizontal true if bouncing horizontally, false if vertically
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            this.velocityX = -this.velocityX;
        } else {
            this.velocityY = -this.velocityY;
        }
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
            return this.x + RADIUS > paddle.getX() && 
                   this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + RADIUS > paddle.getY() && 
                   this.y - RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + RADIUS > brick.getX() && 
                   this.x - RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + RADIUS > brick.getY() && 
                   this.y - RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }

    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }
}