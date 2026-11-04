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
     * Constructor for Tank class.
     * Initializes tank position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank by a fixed amount in the current direction.
     * This is a simplified implementation - in a real game this would
     * involve more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * This creates a new bullet at the tank's current position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}