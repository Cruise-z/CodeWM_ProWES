/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank with default position.
     *
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * In a real implementation, this would handle directional movement.
     */
    public void move() {
        // Simplified movement - move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     *
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Simplified firing - create bullet at current tank position
        return new Bullet(this.x, this.y);
    }

    /**
     * Updates the tank's state.
     * In a more complex implementation, this could handle animation or other updates.
     */
    public void update() {
        // Placeholder for future updates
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
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}