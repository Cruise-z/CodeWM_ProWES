/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** X velocity of the ball */
    private int dx;
    
    /** Y velocity of the ball */
    private int dy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor to initialize the ball at a given position with default speed
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Ball(int x, int y) {
        this(x, y, DEFAULT_SPEED);
    }
    
    /**
     * Constructor to initialize the ball at a given position with specified speed
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = speed;
    }
    
    /**
     * Updates the ball position based on its velocity
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces
     * @param direction the direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            this.dx = -this.dx;
        } else if ("vertical".equals(direction)) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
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
     * Gets the x coordinate of the ball
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball
     * @return radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}