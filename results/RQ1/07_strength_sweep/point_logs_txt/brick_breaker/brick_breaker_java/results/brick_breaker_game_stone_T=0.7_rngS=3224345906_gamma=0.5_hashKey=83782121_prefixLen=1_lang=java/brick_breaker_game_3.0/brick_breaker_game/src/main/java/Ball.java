/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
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
    
    /** Width of the ball */
    private static final int WIDTH = 10;
    
    /** Height of the ball */
    private static final int HEIGHT = 10;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param dx initial x velocity
     * @param dy initial y velocity
     */
    public Ball(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Resets the ball to initial position and velocity.
     * 
     * @param x new x coordinate
     * @param y new y coordinate
     * @param dx new x velocity
     * @param dy new y velocity
     */
    public void reset(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + WIDTH > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + HEIGHT > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + WIDTH > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + HEIGHT > brick.getY();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the ball.
     * 
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the ball.
     * 
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}