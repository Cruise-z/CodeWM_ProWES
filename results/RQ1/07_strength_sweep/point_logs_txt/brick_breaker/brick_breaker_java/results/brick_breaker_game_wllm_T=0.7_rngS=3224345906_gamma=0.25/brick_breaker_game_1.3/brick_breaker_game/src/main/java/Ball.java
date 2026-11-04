/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private int x;
    
    /** The y-coordinate of the ball */
    private int y;
    
    /** The radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** The speed of the ball in the x direction */
    private int speedX;
    
    /** The speed of the ball in the y direction */
    private int speedY;
    
    /** Game width */
    private static final int GAME_WIDTH = 800;
    
    /** Game height */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with random initial speed.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.speedX = 5; // Initial horizontal speed
        this.speedY = -5; // Initial vertical speed (upward)
    }
    
    /**
     * Moves the ball according to its current speed.
     * Updates the ball's position based on its speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Bounces the ball off a surface.
     * Changes the ball's direction based on the surface it hit.
     *
     * @param direction the direction of the bounce ("x" or "y")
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
     * This method determines if the ball collides with a given object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the object, false otherwise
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
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public int getY() {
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