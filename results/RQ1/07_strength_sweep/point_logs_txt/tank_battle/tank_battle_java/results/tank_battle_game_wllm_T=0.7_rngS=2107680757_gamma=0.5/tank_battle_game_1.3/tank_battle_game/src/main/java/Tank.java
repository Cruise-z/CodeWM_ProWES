/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing functionality.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * This is a placeholder implementation - actual movement logic would depend
     * on game mechanics (e.g., input handling, AI, etc.)
     */
    public void move() {
        // Placeholder for movement logic
        // In a real implementation, this might involve:
        // - Input processing
        // - Physics calculations
        // - Boundary checking
        this.x += 1; // Simple movement for demonstration
        this.y += 1; // Simple movement for demonstration
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return The health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health The new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}