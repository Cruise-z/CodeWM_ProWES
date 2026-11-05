/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and destruction logic.
 */
public class Bullet {
    
    // Bullet position
    private int x;
    private int y;
    
    // Bullet state
    private boolean destroyed;
    
    /**
     * Constructor for the Bullet class.
     * 
     * @param x Initial x position of the bullet
     * @param y Initial y position of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would move based on velocity or direction.
     */
    public void move() {
        // Simple movement - move upward by 10 pixels
        y -= 10;
    }
    
    /**
     * Marks the bullet as destroyed.
     * This is typically called when the bullet hits something or goes off-screen.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the bullet has been destroyed.
     * 
     * @return true if the bullet is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the current x position of the bullet.
     * 
     * @return The x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the bullet.
     * 
     * @return The y position
     */
    public int getY() {
        return y;
    }
}