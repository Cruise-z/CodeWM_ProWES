/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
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
     * Constructor initializes a tank at the specified position with default health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * In a real implementation, this would consider direction and map boundaries.
     */
    public void move() {
        // Simple movement - move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet instance or null if no bullet can be fired.
     *
     * @return Bullet instance or null
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    // Getters for tank properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    /**
     * Sets the tank's health.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}