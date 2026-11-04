/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Size of the ball (assuming it's a square). */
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
     * Updates the ball position by moving it according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the horizontal direction of the ball.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Changes the vertical direction of the ball.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        return (this.x < other.getX() + other.getWidth() &&
                this.x + this.SIZE > other.getX() &&
                this.y < other.getY() + other.getHeight() &&
                this.y + this.SIZE > other.getY());
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return size
     */
    public int getSize() {
        return SIZE;
    }
}