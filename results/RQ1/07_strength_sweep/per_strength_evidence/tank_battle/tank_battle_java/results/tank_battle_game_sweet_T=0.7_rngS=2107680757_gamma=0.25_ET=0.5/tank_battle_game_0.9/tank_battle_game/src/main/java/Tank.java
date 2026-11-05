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
     * This is a basic implementation that moves the tank right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Makes the tank fire a bullet.
     * Creates and returns a new bullet at the tank's position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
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