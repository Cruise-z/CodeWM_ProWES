/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and expiration logic.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet velocity
    private int velocityX;
    private int velocityY;
    
    // Bullet dimensions
    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    
    // Expiration flag
    private boolean expired;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet at specified position with default velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = 10; // Move right by default
        this.velocityY = 0;
        this.expired = false;
    }
    
    /**
     * Moves the bullet based on its velocity.
     * Updates bullet position and marks as expired if it goes out of bounds.
     */
    public void move() {
        // Update position based on velocity
        x += velocityX;
        y += velocityY;
        
        // Mark as expired if bullet goes out of map boundaries
        if (x < 0 || x > 600 || y < 0 || y > 500) {
            expired = true;
        }
    }
    
    /**
     * Checks if the bullet has expired (out of bounds or hit something).
     *
     * @return true if bullet is expired, false otherwise
     */
    public boolean isExpired() {
        return expired;
    }
    
    /**
     * Gets the bullet's x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the bullet's width.
     *
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the bullet's height.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}