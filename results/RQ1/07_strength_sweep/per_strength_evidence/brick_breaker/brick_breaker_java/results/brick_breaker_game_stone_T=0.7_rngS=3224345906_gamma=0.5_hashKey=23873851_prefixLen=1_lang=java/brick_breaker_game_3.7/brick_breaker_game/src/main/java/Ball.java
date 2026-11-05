/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Diameter of the ball. */
    private static final int DIAMETER = 20;
    
    /** Horizontal speed of the ball. */
    private int dx;
    
    /** Vertical speed of the ball. */
    private int dy;
    
    /** Minimum x position (left boundary of the window). */
    private static final int MIN_X = 0;
    
    /** Maximum x position (right boundary of the window). */
    private static final int MAX_X = 800 - DIAMETER;
    
    /** Minimum y position (top boundary of the window). */
    private static final int MIN_Y = 0;
    
    /** Maximum y position (bottom boundary of the window). */
    private static final int MAX_Y = 600 - DIAMETER;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = 3; // Initial horizontal speed
        this.dy = -3; // Initial vertical speed
    }

    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Changes the direction of the ball based on the collision surface.
     *
     * @param axis the axis along which the ball bounced ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.dx = -this.dx;
        } else if ("y".equals(axis)) {
            this.dy = -this.dy;
        }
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
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + DIAMETER > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + DIAMETER > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + DIAMETER > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + DIAMETER > brick.getY();
        }
        return false;
    }

    /**
     * Gets the current x position of the ball.
     *
     * @return x position of the ball
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the ball.
     *
     * @return y position of the ball
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the diameter of the ball.
     *
     * @return diameter of the ball
     */
    public int getDiameter() {
        return DIAMETER;
    }
}