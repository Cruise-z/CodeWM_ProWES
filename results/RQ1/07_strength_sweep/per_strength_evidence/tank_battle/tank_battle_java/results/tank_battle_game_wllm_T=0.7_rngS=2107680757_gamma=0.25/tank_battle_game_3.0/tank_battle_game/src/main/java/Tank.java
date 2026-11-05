/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for the Tank class.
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
     * Moves the tank by one unit in the current direction.
     * This is a basic implementation - in a real game this would be more complex.
     */
    public void move() {
        // Simple movement logic - move right
        x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    // Getters
    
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