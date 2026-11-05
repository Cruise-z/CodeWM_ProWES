/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor initializes a tank with specified position.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank by incrementing its x and y coordinates.
     * In a real implementation, this would handle direction and speed.
     */
    public void move() {
        // Simple movement - move right and down
        this.x += 5;
        this.y += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new bullet instance or null if unable to fire
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return Health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}