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
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;

    /**
     * Constructor initializes a tank with default position and health.
     */
    public Tank() {
        this(DEFAULT_X, DEFAULT_Y, DEFAULT_HEALTH);
    }

    /**
     * Constructor initializes a tank at specified position with default health.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this(x, y, DEFAULT_HEALTH);
    }

    /**
     * Constructor initializes a tank at specified position with specified health.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     * @param health the initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank to a new position.
     * In a real implementation, this would contain movement logic.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        x += 10;
    }

    /**
     * Fires a bullet from the tank.
     * The bullet is fired in the direction the tank is facing.
     *
     * @return the newly created bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        return new Bullet(x, y);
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