/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and its bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball in the x direction. */
    private double speedX;
    
    /** Speed of the ball in the y direction. */
    private double speedY;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /** Game width boundary. */
    private static final int GAME_WIDTH = 800;
    
    /** Game height boundary. */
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
        this.speedX = DEFAULT_SPEED;
        this.speedY = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Changes the direction of the ball when it hits a wall or object.
     *
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.speedX = -this.speedX;
        } else if ("y".equals(axis)) {
            this.speedY = -this.speedY;
        }
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = DEFAULT_SPEED;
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
            return (this.x + BALL_RADIUS > paddle.getX() && 
                    this.x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + BALL_RADIUS > paddle.getY() && 
                    this.y - BALL_RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + BALL_RADIUS > brick.getX() && 
                    this.x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + BALL_RADIUS > brick.getY() && 
                    this.y - BALL_RADIUS < brick.getY() + brick.getHeight());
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
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}