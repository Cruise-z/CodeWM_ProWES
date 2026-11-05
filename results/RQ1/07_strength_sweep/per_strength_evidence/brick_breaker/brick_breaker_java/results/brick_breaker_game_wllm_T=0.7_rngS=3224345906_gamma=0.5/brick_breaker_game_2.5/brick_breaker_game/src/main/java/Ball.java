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
    
    /** Default radius of the ball. */
    private static final int DEFAULT_RADIUS = 10;
    
    /** Default width of the ball. */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the ball. */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructs a new Ball with the specified initial position and velocity.
     *
     * @param x Initial x-coordinate of the ball.
     * @param y Initial y-coordinate of the ball.
     * @param velocityX Initial horizontal velocity of the ball.
     * @param velocityY Initial vertical velocity of the ball.
     */
    public Ball(int x, int y, int velocityX, int velocityY) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Changes the ball's direction when it bounces off a surface.
     * This method modifies the ball's velocity to simulate a bounce.
     */
    public void bounce() {
        velocityY = -velocityY;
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
    
    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return The x-coordinate of the ball.
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x-coordinate of the ball.
     *
     * @param x The new x-coordinate of the ball.
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return The y-coordinate of the ball.
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y-coordinate of the ball.
     *
     * @param y The new y-coordinate of the ball.
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return The width of the ball.
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return The height of the ball.
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return The horizontal velocity of the ball.
     */
    public int getVelocityX() {
        return velocityX;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param velocityX The new horizontal velocity of the ball.
     */
    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return The vertical velocity of the ball.
     */
    public int getVelocityY() {
        return velocityY;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param velocityY The new vertical velocity of the ball.
     */
    public void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }
}