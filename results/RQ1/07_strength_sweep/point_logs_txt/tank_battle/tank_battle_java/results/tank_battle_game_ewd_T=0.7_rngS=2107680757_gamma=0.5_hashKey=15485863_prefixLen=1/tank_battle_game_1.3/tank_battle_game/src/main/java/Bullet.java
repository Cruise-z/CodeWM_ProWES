/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int MOVE_DISTANCE = 15;
    
    /**
     * Constructor for the Bullet class.
     * 
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet one step forward.
     * In a real implementation, this would consider direction and boundaries.
     */
    public void move() {
        // Simple movement - move right by default
        this.x += MOVE_DISTANCE;
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
}