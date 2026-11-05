/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    
    // Bullet properties
    private int x;
    private int y;
    private int directionX;
    private int directionY;
    private boolean active;
    
    /**
     * Constructor for the Bullet class.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param directionX X component of bullet direction
     * @param directionY Y component of bullet direction
     */
    public Bullet(int x, int y, int directionX, int directionY) {
        this.x = x;
        this.y = y;
        this.directionX = directionX;
        this.directionY = directionY;
        this.active = true;
    }
    
    /**
     * Moves the bullet based on its current direction.
     */
    public void move() {
        this.x += this.directionX;
        this.y += this.directionY;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Checks if the bullet is still active.
     * 
     * @return True if the bullet is active, false otherwise
     */
    public boolean isActive() {
        return this.active;
    }
    
    /**
     * Deactivates the bullet.
     * This is typically called when the bullet goes off-screen or hits something.
     */
    public void deactivate() {
        this.active = false;
    }
}