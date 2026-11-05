/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default velocity.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = 2;  // Initial horizontal speed
        this.dy = -2; // Initial vertical speed (upward)
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * Reverses the velocity in the specified direction.
     *
     * @param vertical true if bouncing vertically (reverse y velocity),
     *                 false if bouncing horizontally (reverse x velocity)
     */
    public void bounce(boolean vertical) {
        if (vertical) {
            dy = -dy; // Reverse vertical direction
        } else {
            dx = -dx; // Reverse horizontal direction
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     * Uses simple rectangular intersection detection.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        int otherX = other.getX();
        int otherY = other.getY();
        int otherWidth = other.getWidth();
        int otherHeight = other.getHeight();
        
        // Simple rectangle intersection
        return x < otherX + otherWidth &&
               x + SIZE > otherX &&
               y < otherY + otherHeight &&
               y + SIZE > otherY;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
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
        return SIZE;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public int getDx() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public int getDy() {
        return dy;
    }
}