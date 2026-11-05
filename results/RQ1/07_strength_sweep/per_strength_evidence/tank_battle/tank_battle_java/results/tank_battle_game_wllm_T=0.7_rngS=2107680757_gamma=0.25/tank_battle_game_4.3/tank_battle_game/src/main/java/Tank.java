/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank at the specified position.
     *
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Move the tank one step in its current direction.
     * This is a basic implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fire a bullet from the tank.
     * This creates a new bullet at the tank's current position.
     *
     * @return A new Bullet object fired from this tank
     */
    public Bullet fire() {
        return new Bullet(this.x, this.y);
    }

    /**
     * Get the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Apply damage to the tank.
     *
     * @param damage Damage amount to be applied
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}