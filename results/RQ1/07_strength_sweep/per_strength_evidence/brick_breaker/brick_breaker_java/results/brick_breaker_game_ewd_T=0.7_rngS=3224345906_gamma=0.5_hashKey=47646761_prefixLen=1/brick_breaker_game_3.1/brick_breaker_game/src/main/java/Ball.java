/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private int velocityX;
    
    /** Vertical velocity of the ball */
    private int velocityY;
    
    /** Minimum X coordinate (left edge of the window) */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right edge of the window) */
    private static final int MAX_X = 800 - SIZE;
    
    /** Minimum Y coordinate (top edge of the window) */
    private static final int MIN_Y = 0;
    
    /** Maximum Y coordinate (bottom edge of the window) */
    private static final int MAX_Y = 600 - SIZE;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = 2;  // Default horizontal speed
        this.velocityY = -2; // Default vertical speed (upwards)
    }
    
    /**
     * Moves the ball according to its velocity.
     * This method should be called every frame to update the ball's position.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Changes the horizontal direction of the ball.
     * Called when the ball hits a wall or paddle.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Changes the vertical direction of the ball.
     * Called when the ball hits a wall, paddle, or brick.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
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
        
        return (this.x < other.getX() + other.getWidth() &&
                this.x + SIZE > other.getX() &&
                this.y < other.getY() + other.getHeight() &&
                this.y + SIZE > other.getY());
    }
    
    /**
     * Gets the X coordinate of the ball.
     * 
     * @return the X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     * 
     * @return the Y coordinate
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
     * Gets the width of the ball.
     * 
     * @return the width (same as size for a square ball)
     */
    public int getWidth() {
        return SIZE;
    }
    
    /**
     * Gets the height of the ball.
     * 
     * @return the height (same as size for a square ball)
     */
    public int getHeight() {
        return SIZE;
    }
}