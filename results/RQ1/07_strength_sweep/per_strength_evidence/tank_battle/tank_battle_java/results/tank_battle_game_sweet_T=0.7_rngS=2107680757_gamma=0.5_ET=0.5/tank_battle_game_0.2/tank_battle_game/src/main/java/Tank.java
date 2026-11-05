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
        this.x = 0;
        this.y = 0;
        this.health = 100;
    }
    
    /**
     * Constructor for Tank class with specified position.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Creates and returns a new bullet at the tank's current position.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }
    
    // Getters and setters for tank properties
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the tank.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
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
     * Sets the y coordinate of the tank.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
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