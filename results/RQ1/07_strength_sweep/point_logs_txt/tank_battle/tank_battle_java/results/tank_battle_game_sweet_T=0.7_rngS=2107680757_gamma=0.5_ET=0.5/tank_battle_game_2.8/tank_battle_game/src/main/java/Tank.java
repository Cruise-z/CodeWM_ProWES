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
     * Constructor for Tank class.
     * Initializes tank with given position and default health.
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
     * Moves the tank by one unit in the current direction.
     * This is a placeholder implementation - actual movement logic 
     * would depend on game mechanics and input handling.
     */
    public void move() {
        // Simple movement logic - move right by 1 unit
        x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * This creates a new bullet at the tank's current position.
     *
     * @return newly created bullet
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(x, y);
    }
    
    // Getters and setters
    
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
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}