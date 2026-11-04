/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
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
    
    /** Horizontal speed of the ball */
    private int dx;
    
    /** Vertical speed of the ball */
    private int dy;
    
    /** Default constructor initializes the ball at the center top */
    public Ball() {
        this.x = 400;   // Centered horizontally
        this.y = 300;   // Middle of the screen
        this.width = 10;
        this.height = 10;
        this.dx = 2;    // Initial horizontal speed
        this.dy = -2;   // Initial vertical speed (upward)
    }
    
    /** 
     * Move the ball according to its current velocity
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /** 
     * Bounce the ball off a surface
     * @param direction either "horizontal" or "vertical" to determine bounce direction
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            dx = -dx;  // Reverse horizontal direction
        } else if ("vertical".equals(direction)) {
            dy = -dy;  // Reverse vertical direction
        }
    }
    
    /** 
     * Reset the ball position to the starting point
     */
    public void resetPosition() {
        this.x = 400;
        this.y = 300;
        this.dx = 2;
        this.dy = -2;
    }
    
    /** 
     * Check if the ball intersects with another object (like paddle or brick)
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + width > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + height > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + width > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + height > brick.getY();
        }
        return false;
    }
    
    /** 
     * Get the current x coordinate of the ball
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Get the current y coordinate of the ball
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Get the width of the ball
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /** 
     * Get the height of the ball
     * @return height
     */
    public int getHeight() {
        return height;
    }
}