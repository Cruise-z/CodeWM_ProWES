/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    
    // Bullet position
    private int x;
    private int y;
    
    // Bullet state
    private boolean active;
    
    /**
     * Constructor for the Bullet class.
     * 
     * @param x Initial x position of the bullet
     * @param y Initial y position of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.active = true;  // Bullets are active when created
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would move based on velocity or direction.
     */
    public void move() {
        // Simple movement - move up by 10 pixels (assuming Y increases downward)
        y -= 10;
    }
    
    /**
     * Gets the current x position of the bullet.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the bullet.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }
    
    /**
     * Checks if the bullet is still active.
     * 
     * @return true if bullet is active, false otherwise
     */
    public boolean isActive() {
        return active;
    }
    
    /**
     * Marks the bullet as inactive.
     * This is typically called when the bullet hits something or goes off-screen.
     */
    public void deactivate() {
        this.active = false;
    }
}