/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's top-left corner. */
    private int x;
    
    /** Y coordinate of the ball's top-left corner. */
    private int y;
    
    /** Width of the ball. */
    private int width;
    
    /** Height of the ball. */
    private int height;
    
    /** Horizontal velocity of the ball. */
    private int velocityX;
    
    /** Vertical velocity of the ball. */
    private int velocityY;
    
    /** Default ball width. */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default ball height. */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructor initializes the ball with given position and velocity.
     *
     * @param x Initial x coordinate of the ball.
     * @param y Initial y coordinate of the ball.
     * @param velocityX Initial horizontal velocity of the ball.
     * @param velocityY Initial vertical velocity of the ball.
     */
    public Ball(int x, int y, int velocityX, int velocityY) {
        this.x = x;
        this.y = y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Changes the ball's direction when it collides with a surface.
     * This method reverses the appropriate velocity component(s).
     */
    public void bounce() {
        velocityX = -velocityX;
        velocityY = -velocityY;
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return The x coordinate.
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return The y coordinate.
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return The width.
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return The height.
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return The horizontal velocity.
     */
    public int getVelocityX() {
        return velocityX;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return The vertical velocity.
     */
    public int getVelocityY() {
        return velocityY;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param velocityX The new horizontal velocity.
     */
    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param velocityY The new vertical velocity.
     */
    public void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }
    
    /**
     * Sets the x coordinate of the ball.
     *
     * @param x The new x coordinate.
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball.
     *
     * @param y The new y coordinate.
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        return x < other.getX() + other.getWidth() &&
               x + width > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + height > other.getY();
    }
}