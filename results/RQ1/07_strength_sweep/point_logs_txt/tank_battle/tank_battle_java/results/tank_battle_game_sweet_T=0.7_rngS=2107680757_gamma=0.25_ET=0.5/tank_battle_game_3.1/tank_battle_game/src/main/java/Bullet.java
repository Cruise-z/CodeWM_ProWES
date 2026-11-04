/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement mechanics.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int MOVE_DISTANCE = 15;
    
    /**
     * Constructor initializes a bullet with a specific position.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the bullet one step forward.
     * This is a simplified movement implementation - moves right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Get the current x coordinate of the bullet.
     * 
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the current y coordinate of the bullet.
     * 
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }
}