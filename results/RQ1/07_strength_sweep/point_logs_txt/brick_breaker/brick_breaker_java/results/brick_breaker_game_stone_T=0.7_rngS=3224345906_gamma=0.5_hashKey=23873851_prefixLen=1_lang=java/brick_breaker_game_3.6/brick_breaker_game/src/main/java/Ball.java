/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X velocity of the ball. */
    private int dx;
    
    /** Y velocity of the ball. */
    private int dy;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball based on its current position and velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            dx = -dx;
        } else if ("y".equals(direction)) {
            dy = -dy;
        }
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
            return x + RADIUS > paddle.getX() && 
                   x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + RADIUS > paddle.getY() && 
                   y - RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + RADIUS > brick.getX() && 
                   x - RADIUS < brick.getX() + brick.getWidth() &&
                   y + RADIUS > brick.getY() && 
                   y - RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }
}