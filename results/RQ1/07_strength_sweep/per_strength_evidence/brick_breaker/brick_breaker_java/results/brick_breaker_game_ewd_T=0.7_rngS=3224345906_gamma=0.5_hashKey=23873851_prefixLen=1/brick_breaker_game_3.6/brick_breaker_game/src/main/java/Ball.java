/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private int speedX;
    
    /** Vertical speed of the ball. */
    private int speedY;
    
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
        this.speedX = 3;
        this.speedY = -3;
    }
    
    /**
     * Updates the ball position based on its speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Changes the horizontal direction of the ball.
     */
    public void bounceX() {
        this.speedX = -this.speedX;
    }
    
    /**
     * Changes the vertical direction of the ball.
     */
    public void bounceY() {
        this.speedY = -this.speedY;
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
        
        int otherX = other.getX();
        int otherY = other.getY();
        int otherWidth = other.getWidth();
        int otherHeight = other.getHeight();
        
        // Check if the ball's boundaries intersect with the other object's boundaries
        return (this.x < otherX + otherWidth &&
                this.x + SIZE > otherX &&
                this.y < otherY + otherHeight &&
                this.y + SIZE > otherY);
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