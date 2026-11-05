/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Diameter of the ball. */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Speed factor for the ball movement. */
    private static final double SPEED_FACTOR = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default velocity.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED_FACTOR;
        this.dy = -SPEED_FACTOR;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the ball's direction based on the collision type.
     *
     * @param direction the direction of the bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            dx = -dx;
        } else if ("vertical".equals(direction)) {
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
            return x >= paddle.getX() && 
                   x <= paddle.getX() + paddle.getWidth() && 
                   y >= paddle.getY() && 
                   y <= paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x >= brick.getX() && 
                   x <= brick.getX() + brick.getWidth() && 
                   y >= brick.getY() && 
                   y <= brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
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