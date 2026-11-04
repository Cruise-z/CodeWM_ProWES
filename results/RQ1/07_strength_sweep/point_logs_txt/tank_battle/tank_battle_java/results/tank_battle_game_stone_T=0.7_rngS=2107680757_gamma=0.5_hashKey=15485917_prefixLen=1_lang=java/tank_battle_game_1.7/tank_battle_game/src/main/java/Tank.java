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
     * Initializes tank at specified position with default health.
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
     * Moves the tank to a new position.
     * In a simplified implementation, this just moves the tank by 10 units in x direction.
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
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     *
     * @return health value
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