/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Game area width. */
    private static final int GAME_WIDTH = 800;
    
    /** Game area height. */
    private static final int GAME_HEIGHT = 600;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = 2.0; // Initial horizontal speed
        this.dy = -2.0; // Initial vertical speed
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball horizontally (changes horizontal direction).
     */
    public void bounceHorizontal() {
        dx = -dx;
    }
    
    /**
     * Bounces the ball vertically (changes vertical direction).
     */
    public void bounceVertical() {
        dy = -dy;
    }
    
    /**
     * Sets the direction of the ball.
     *
     * @param dx horizontal direction (-1, 0, or 1)
     * @param dy vertical direction (-1 or 1)
     */
    public void setDirection(int dx, int dy) {
        this.dx = dx * 2.0;
        this.dy = dy * 2.0;
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = 2.0;
        this.dy = -2.0;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + SIZE/2 > paddle.getX() && 
                   x - SIZE/2 < paddle.getX() + paddle.getWidth() &&
                   y + SIZE/2 > paddle.getY() && 
                   y - SIZE/2 < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + SIZE/2 > brick.getX() && 
                   x - SIZE/2 < brick.getX() + brick.getWidth() &&
                   y + SIZE/2 > brick.getY() && 
                   y - SIZE/2 < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
}