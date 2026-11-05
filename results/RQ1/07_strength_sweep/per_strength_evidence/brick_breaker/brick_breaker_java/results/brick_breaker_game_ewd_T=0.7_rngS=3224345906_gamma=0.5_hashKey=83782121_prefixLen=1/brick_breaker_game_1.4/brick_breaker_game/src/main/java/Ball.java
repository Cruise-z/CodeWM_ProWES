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
    
    /** Game width boundary. */
    private static final int GAME_WIDTH = 800;
    
    /** Game height boundary. */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Constructor to initialize the ball at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.speedX = 3.0;
        this.speedY = -3.0;
    }
    
    /**
     * Moves the ball based on its current position and speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            speedX = -speedX;
        } else if ("y".equals(axis)) {
            speedY = -speedY;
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
        this.speedX = 3.0;
        this.speedY = -3.0;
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
            return x + BALL_RADIUS > paddle.getX() && 
                   x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + BALL_RADIUS > paddle.getY() && 
                   y - BALL_RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + BALL_RADIUS > brick.getX() && 
                   x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                   y + BALL_RADIUS > brick.getY() && 
                   y - BALL_RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}