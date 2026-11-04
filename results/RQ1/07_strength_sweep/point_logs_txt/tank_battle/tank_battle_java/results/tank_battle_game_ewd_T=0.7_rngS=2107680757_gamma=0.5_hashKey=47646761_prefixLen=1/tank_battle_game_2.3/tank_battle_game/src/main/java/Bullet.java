/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement behavior.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor initializes a bullet with specified position.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by incrementing its x and y coordinates.
     * In a real implementation, this would handle direction and speed.
     */
    public void move() {
        // Simple movement - move right
        this.x += 10;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
}