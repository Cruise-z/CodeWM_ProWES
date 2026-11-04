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
     * Moves the bullet by updating its position.
     * In a real implementation, this would handle bullet trajectory and speed.
     */
    public void move() {
        // For simplicity, we'll just increment the y position (bullet moves upward)
        // In a real game, this would handle velocity and direction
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