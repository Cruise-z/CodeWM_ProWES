/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default values
    private static final int MOVE_DISTANCE = 20;
    
    /**
     * Constructor to create a bullet at specified position.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the bullet one step in the current direction.
     * This is a simplified implementation that moves the bullet upward.
     */
    public void move() {
        // Simple movement logic - moves upward
        this.y -= MOVE_DISTANCE;
    }
    
    /**
     * Get the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}