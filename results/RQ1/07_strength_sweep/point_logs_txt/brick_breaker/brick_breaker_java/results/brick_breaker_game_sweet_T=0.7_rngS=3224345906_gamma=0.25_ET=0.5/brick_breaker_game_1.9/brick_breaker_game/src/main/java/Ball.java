/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Width of the ball */
    private int width;
    
    /** Height of the ball */
    private int height;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Default constructor initializes the ball with default values */
    public Ball() {
        this.x = 400;
        this.y = 300;
        this.width = 10;
        this.height = 10;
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
     * Bounce the ball off a surface.
     * @param direction Direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            dx = -dx;
        } else if ("vertical".equals(direction)) {
            dy = -dy;
        }
    }
    
    /**
     * Reset the ball position to the center.
     */
    public void resetPosition() {
        x = 400;
        y = 300;
        dx = 2;
        dy = -2;
    }
    
    /**
     * Check if the ball intersects with another object.
     * @param other The object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + width > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + height > paddle.getY();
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
     * Get the width of the ball.
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Get the height of the ball.
     * @return height
     */
    public int getHeight() {
        return height;
    }
}