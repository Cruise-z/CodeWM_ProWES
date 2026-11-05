/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Size of the ball. */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private int dx;
    
    /** Vertical speed of the ball. */
    private int dy;
    
    /** Default constructor initializes the ball at the center of the screen. */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = 3; // Initial horizontal speed
        this.dy = -3; // Initial vertical speed (upward)
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball either horizontally or vertically.
     *
     * @param horizontal true for horizontal bounce, false for vertical bounce
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            dx = -dx; // Reverse horizontal direction
        } else {
            dy = -dy; // Reverse vertical direction
        }
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return x < other.getX() + other.getWidth() &&
               x + SIZE > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + SIZE > other.getY();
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
     * Gets the size of the ball.
     *
     * @return size of the ball
     */
    public int getSize() {
        return SIZE;
    }
}