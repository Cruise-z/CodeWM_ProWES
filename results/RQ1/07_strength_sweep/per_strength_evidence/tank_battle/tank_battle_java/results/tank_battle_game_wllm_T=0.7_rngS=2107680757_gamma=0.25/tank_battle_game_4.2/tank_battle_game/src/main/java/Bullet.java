/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 5;
    
    /**
     * Constructor initializes a bullet at the specified position.
     * 
     * @param x The initial x coordinate of the bullet
     * @param y The initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet one step forward.
     * In a real implementation, this would involve direction tracking,
     * but for simplicity, we're moving right by default.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }
}