/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - move right by 2 units
        this.x += 2;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     * 
     * @return x-coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     * 
     * @return y-coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
}