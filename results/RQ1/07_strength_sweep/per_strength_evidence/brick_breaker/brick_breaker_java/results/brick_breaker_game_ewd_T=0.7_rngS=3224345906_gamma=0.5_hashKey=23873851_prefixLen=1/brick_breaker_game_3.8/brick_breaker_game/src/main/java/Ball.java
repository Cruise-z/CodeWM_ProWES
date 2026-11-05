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
    private static final int SIZE = 10;
    
    /** Horizontal speed of the ball. */
    private int dx;
    
    /** Vertical speed of the ball. */
    private int dy;
    
    /** Minimum x position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum x position (right boundary). */
    private static final int MAX_X = 800 - SIZE; // Assuming window width is 800
    
    /** Minimum y position (top boundary). */
    private static final int MIN_Y = 0;
    
    /** Maximum y position (bottom boundary). */
    private static final int MAX_Y = 600 - SIZE; // Assuming window height is 600
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        // Initialize ball with random direction
        this.dx = 2;
        this.dy = -2;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        // Update position
        x += dx;
        y += dy;
        
        // Boundary checks (optional, can be handled in Game.update())
        if (x <= MIN_X || x >= MAX_X) {
            dx = -dx;
        }
        if (y <= MIN_Y || y >= MAX_Y) {
            dy = -dy;
        }
    }
    
    /**
     * Changes the horizontal direction of the ball.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Changes the vertical direction of the ball.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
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
     * Gets the current x position of the ball.
     *
     * @return x position of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the ball.
     *
     * @return y position of the ball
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