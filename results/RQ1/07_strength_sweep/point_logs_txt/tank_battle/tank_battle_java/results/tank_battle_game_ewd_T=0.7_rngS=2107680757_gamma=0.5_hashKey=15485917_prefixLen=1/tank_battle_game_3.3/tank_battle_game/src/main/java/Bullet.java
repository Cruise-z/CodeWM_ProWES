/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement mechanics.
 */
public class Bullet {
    /** X coordinate of the bullet's position */
    private int x;
    
    /** Y coordinate of the bullet's position */
    private int y;
    
    /** Default constructor initializes bullet at position (0, 0) */
    public Bullet() {
        this(0, 0);
    }
    
    /** 
     * Constructor that initializes bullet at specified position
     * 
     * @param x X coordinate of the bullet's initial position
     * @param y Y coordinate of the bullet's initial position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /** 
     * Move the bullet one unit in the current direction
     * In a more complete implementation, this would handle direction and movement logic
     */
    public void move() {
        // Simple movement logic - moves right by 10 units
        this.x += 10;
    }
    
    /** 
     * Get the current X position of the bullet
     * 
     * @return X coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /** 
     * Get the current Y position of the bullet
     * 
     * @return Y coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
}