/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_DISTANCE = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor to initialize a tank with given position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in the current direction.
     * For this implementation, we'll move the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Makes the tank fire a bullet.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // For simplicity, we'll create a bullet at the tank's position
        // In a real implementation, this might depend on tank orientation
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(MAX_HEALTH, health));
    }
}