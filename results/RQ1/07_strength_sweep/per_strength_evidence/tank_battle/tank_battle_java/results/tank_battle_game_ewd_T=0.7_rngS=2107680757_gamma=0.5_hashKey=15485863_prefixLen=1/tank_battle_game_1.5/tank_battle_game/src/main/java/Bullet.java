/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and state management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private boolean hit;
    
    // Constants for bullet movement
    private static final int BULLET_SPEED = 10;
    private static final int BULLET_WIDTH = 5;
    private static final int BULLET_HEIGHT = 5;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.hit = false;
    }
    
    /**
     * Moves the bullet forward.
     * This is a placeholder implementation - in a real game this would include
     * direction handling.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += BULLET_SPEED;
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
    
    /**
     * Gets the width of the bullet.
     * 
     * @return width of the bullet
     */
    public int getWidth() {
        return this.BULLET_WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return height of the bullet
     */
    public int getHeight() {
        return this.BULLET_HEIGHT;
    }
    
    /**
     * Marks the bullet as hit.
     */
    public void setHit() {
        this.hit = true;
    }
    
    /**
     * Checks if the bullet has been hit.
     * 
     * @return true if bullet has been hit, false otherwise
     */
    public boolean isHit() {
        return this.hit;
    }
}