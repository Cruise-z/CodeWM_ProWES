/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private boolean isActive;
    
    /**
     * Constructor for the Bullet class.
     * Initializes the bullet with specified position and sets it as active.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.isActive = true;
    }
    
    /**
     * Moves the bullet to a new position.
     * This method updates the bullet's x and y coordinates.
     */
    public void move() {
        // Simple movement logic - move right
        x += 10;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Checks if the bullet is currently active.
     * 
     * @return true if bullet is active, false otherwise
     */
    public boolean isActive() {
        return isActive;
    }
    
    /**
     * Deactivates the bullet.
     * This marks the bullet as inactive, typically when it expires or hits something.
     */
    public void deactivate() {
        this.isActive = false;
    }
}