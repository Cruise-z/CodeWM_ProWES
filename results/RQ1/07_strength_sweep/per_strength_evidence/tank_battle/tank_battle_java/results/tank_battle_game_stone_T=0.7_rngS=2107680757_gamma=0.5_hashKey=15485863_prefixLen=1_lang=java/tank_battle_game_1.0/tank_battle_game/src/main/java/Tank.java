/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing logic.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for Tank.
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
     * In a real implementation, this would contain movement logic
     * such as checking boundaries and updating position.
     */
    public void move() {
        // Simple movement logic - moves tank right by 10 units
        // In a full implementation, this would include boundary checking
        this.x += 10;
    }
    
    /**
     * Makes the tank fire a bullet.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return Bullet object representing the fired bullet, or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple firing logic - creates a bullet in front of the tank
        // In a full implementation, this would include cooldowns and direction
        return new Bullet(x + 50, y + 25); // Position bullet in front of tank
    }
    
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