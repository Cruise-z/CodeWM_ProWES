/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Diameter of the ball */
    private int diameter;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Default constructor initializes the ball with default values */
    public Ball() {
        this.x = 400;
        this.y = 300;
        this.diameter = 10;
        this.dx = 2;
        this.dy = -2;
    }
    
    /**
     * Move the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounce the ball horizontally.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Bounce the ball vertically.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Check if the ball intersects with another object.
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + diameter > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + diameter > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + diameter > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + diameter > brick.getY();
        }
        return false;
    }
    
    /**
     * Get the x coordinate of the ball.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Get the diameter of the ball.
     * @return diameter
     */
    public int getDiameter() {
        return diameter;
    }
}