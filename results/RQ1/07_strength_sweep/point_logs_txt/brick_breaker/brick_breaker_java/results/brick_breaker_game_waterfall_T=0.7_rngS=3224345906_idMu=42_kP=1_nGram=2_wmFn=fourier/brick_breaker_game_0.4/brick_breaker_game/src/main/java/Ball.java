/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The x-speed of the ball. */
    private int speedX;
    
    /** The y-speed of the ball. */
    private int speedY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructs a new Ball with the specified initial position.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = DEFAULT_SPEED;
    }

    /**
     * Moves the ball according to its current speed.
     * Updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Bounces the ball off a surface.
     * Reverses the speed in the specified direction.
     *
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.speedX = -this.speedX;
        } else if ("y".equals(direction)) {
            this.speedY = -this.speedY;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * Uses a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Check if ball's center is within the paddle's bounds
            return (this.x + RADIUS > paddle.getX() && 
                    this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + RADIUS > paddle.getY() && 
                    this.y - RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Check if ball's center is within the brick's bounds
            return (this.x + RADIUS > brick.getX() && 
                    this.x - RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + RADIUS > brick.getY() && 
                    this.y - RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
}