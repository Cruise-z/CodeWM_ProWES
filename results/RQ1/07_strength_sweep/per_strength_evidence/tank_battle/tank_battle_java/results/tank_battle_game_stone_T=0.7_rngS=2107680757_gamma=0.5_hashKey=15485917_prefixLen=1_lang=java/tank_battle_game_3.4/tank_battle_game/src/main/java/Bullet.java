/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and lifecycle management.
 */
public class Bullet {
    /** X coordinate of the bullet's position */
    private int x;
    
    /** Y coordinate of the bullet's position */
    private int y;
    
    /** Direction the bullet is traveling (in degrees) */
    private int direction;
    
    /** Speed of the bullet movement */
    private static final int SPEED = 10;
    
    /** Flag indicating whether the bullet is active (alive) */
    private boolean active;
    
    /** 
     * Constructor that initializes bullet at specified position and direction
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param direction direction in degrees
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.active = true;
    }
    
    /** 
     * Move the bullet forward based on its current direction
     */
    public void move() {
        // Only move if the bullet is active
        if (active) {
            // Calculate new position based on direction and speed
            double radians = Math.toRadians(direction);
            x += (int)(Math.cos(radians) * SPEED);
            y += (int)(Math.sin(radians) * SPEED);
        }
    }
    
    /** 
     * Get the x coordinate of the bullet
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Get the y coordinate of the bullet
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Get the direction of the bullet
     * 
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
    
    /** 
     * Check if the bullet is currently active
     * 
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return active;
    }
    
    /** 
     * Deactivate the bullet (mark as inactive when it hits something or goes off-screen)
     */
    public void deactivate() {
        this.active = false;
    }
}