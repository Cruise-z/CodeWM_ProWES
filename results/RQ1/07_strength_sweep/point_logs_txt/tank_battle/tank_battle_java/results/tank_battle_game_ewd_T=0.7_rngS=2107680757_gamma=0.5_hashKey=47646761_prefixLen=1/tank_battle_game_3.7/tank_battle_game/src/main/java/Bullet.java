/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    
    // Bullet properties
    private int x;
    private int y;
    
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
     * Moves the bullet by one unit in the current direction.
     * In a simplified implementation, this moves the bullet upwards.
     */
    public void move() {
        // Simple movement: move up by 10 units
        this.y -= 10;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return this.y;
    }
}