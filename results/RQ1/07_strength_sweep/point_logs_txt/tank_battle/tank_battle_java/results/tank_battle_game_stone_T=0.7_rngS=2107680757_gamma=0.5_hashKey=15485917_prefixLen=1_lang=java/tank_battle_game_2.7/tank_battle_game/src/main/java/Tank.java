/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor for the Tank class.
     * Initializes a tank at the specified position with default health.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * This is a simplified implementation - in a full game this would handle
     * direction changes and more complex movement logic.
     */
    public void move() {
        // Simplified movement - move right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, null otherwise.
     *
     * @return a Bullet object or null if unable to fire
     */
    public Bullet fire() {
        // In a real implementation, this would create a bullet at the tank's position
        // and with appropriate velocity/direction
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x-coordinate of the tank.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the tank.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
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