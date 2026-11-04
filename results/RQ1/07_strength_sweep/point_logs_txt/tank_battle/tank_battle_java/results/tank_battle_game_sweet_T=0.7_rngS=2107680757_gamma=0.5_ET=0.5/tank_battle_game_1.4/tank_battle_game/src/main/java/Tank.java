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
     * Initializes tank with default position and health.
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
     * Moves the tank by one unit in the current direction.
     * This is a simplified implementation for demonstration.
     */
    public void move() {
        // Move tank one unit to the right for demonstration
        this.x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object with the tank's current position.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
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