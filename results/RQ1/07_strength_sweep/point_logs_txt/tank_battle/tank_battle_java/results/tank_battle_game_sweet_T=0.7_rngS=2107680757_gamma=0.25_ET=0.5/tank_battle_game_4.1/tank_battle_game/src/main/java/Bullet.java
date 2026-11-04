/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int MOVE_DISTANCE = 5;
    
    /**
     * Constructor initializes a bullet at specified position.
     * 
     * @param x X coordinate of the bullet's position
     * @param y Y coordinate of the bullet's position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet one step in its current direction.
     * This is a simplified implementation for the game.
     */
    public void move() {
        // In a real implementation, this would handle movement logic
        // For now, we'll just simulate movement by increasing position
        this.y -= MOVE_DISTANCE;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return X coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return Y coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
}