/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default bullet size
    private static final int BULLET_RADIUS = 5;
    
    /**
     * Constructor to initialize a bullet at a specific position.
     * 
     * @param x X-coordinate of the bullet's position
     * @param y Y-coordinate of the bullet's position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the bullet one step in the current direction.
     * This is a simplified implementation for demonstration purposes.
     */
    public void move() {
        // Simple movement logic - move upward by 10 pixels
        this.y -= 10;
    }
    
    /**
     * Get the bullet's current x-coordinate.
     * 
     * @return X-coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the bullet's current y-coordinate.
     * 
     * @return Y-coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the bullet's radius.
     * 
     * @return Radius of the bullet
     */
    public int getRadius() {
        return BULLET_RADIUS;
    }
}