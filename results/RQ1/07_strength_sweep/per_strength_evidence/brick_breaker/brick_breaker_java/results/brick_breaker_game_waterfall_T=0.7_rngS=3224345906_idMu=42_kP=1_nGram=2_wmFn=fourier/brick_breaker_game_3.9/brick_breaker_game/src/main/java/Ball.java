/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Size of the ball (assuming square shape). */
    private static final int BALL_SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private int dx;
    
    /** Vertical speed of the ball. */
    private int dy;
    
    /** Default constructor initializes the ball at the center of the screen. */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = 5; // Initial horizontal speed
        this.dy = -5; // Initial vertical speed (upward)
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * @param horizontal true if the bounce is horizontal, false if vertical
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
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the boundaries of the ball
        int ballLeft = x;
        int ballRight = x + BALL_SIZE;
        int ballTop = y;
        int ballBottom = y + BALL_SIZE;
        
        // Calculate the boundaries of the other object
        int otherLeft = other.getX();
        int otherRight = other.getX() + other.getWidth();
        int otherTop = other.getY();
        int otherBottom = other.getY() + other.getHeight();
        
        // Check if the rectangles intersect
        return ballRight > otherLeft && 
               ballLeft < otherRight && 
               ballBottom > otherTop && 
               ballTop < otherBottom;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return BALL_SIZE;
    }
}