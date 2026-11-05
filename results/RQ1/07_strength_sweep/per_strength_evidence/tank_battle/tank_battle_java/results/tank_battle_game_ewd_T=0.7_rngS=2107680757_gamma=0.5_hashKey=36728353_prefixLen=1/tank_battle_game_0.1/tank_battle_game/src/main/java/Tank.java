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
     * Default constructor for Tank class.
     * Initializes tank at position (0, 0) with full health.
     */
    public Tank() {
        this(0, 0);
    }
    
    /**
     * Constructor for Tank class with specified initial position.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        x += 1; // Move right by 1 unit
        y += 1; // Move down by 1 unit
    }
    
    /**
     * Fires a bullet from the tank.
     * In a real implementation, this would create and return a new bullet.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}