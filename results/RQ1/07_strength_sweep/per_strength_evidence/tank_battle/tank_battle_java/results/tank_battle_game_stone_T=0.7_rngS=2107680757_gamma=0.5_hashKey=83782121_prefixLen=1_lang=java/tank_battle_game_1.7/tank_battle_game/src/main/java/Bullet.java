/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet.
     * 
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the bullet to a new position.
     * In a real implementation, this would include movement logic with velocity.
     */
    public void move() {
        // For simplicity, we'll just increment the x position
        // In a full implementation, this would handle movement with velocity and direction
        this.x += 10;
    }
    
    /**
     * Get the current x position of the bullet.
     * 
     * @return x position
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the current y position of the bullet.
     * 
     * @return y position
     */
    public int getY() {
        return this.y;
    }
}