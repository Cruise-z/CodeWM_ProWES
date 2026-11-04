/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants
    private static final int SPEED = 5;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor initializes a tank at the specified position with full health.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank one step in its current direction.
     * In this simplified implementation, it moves right.
     */
    public void move() {
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * Returns null if no bullet can be fired (e.g., cooldown period).
     *
     * @return a new Bullet object or null if unable to fire
     */
    public Bullet fire() {
        // Simple implementation - always fire a bullet
        // In a more complex game, this might include cooldown logic
        return new Bullet(this.x + 20, this.y + 10);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return the y coordinate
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