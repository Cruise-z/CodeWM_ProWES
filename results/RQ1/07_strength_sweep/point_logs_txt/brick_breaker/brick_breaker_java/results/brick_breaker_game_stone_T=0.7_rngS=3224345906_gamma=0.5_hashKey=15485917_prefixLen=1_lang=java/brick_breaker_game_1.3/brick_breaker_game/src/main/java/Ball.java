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
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its speed.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce horizontally (change horizontal direction).
     */
    public void bounceHorizontal() {
        dx = -dx;
    }
    
    /**
     * Makes the ball bounce vertically (change vertical direction).
     */
    public void bounceVertical() {
        dy = -dy;
    }
    
    /**
     * Resets the ball to the specified position.
     *
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Sets the direction of the ball based on hit position on the paddle.
     *
     * @param direction normalized direction (-0.5 to 0.5)
     */
    public void setDirection(double direction) {
        // Map direction to horizontal speed (between -4 and 4)
        dx = direction * 4.0;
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