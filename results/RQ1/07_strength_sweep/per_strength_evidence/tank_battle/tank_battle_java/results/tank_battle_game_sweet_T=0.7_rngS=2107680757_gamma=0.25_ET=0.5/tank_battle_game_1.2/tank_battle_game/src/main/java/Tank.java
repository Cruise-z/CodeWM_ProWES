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
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;

    /**
     * Constructor for the Tank class.
     * Initializes a tank with specified position and health.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Default constructor for the Tank class.
     * Initializes a tank at default position with default health.
     */
    public Tank() {
        this(DEFAULT_X, DEFAULT_Y, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank to a new position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        this.x += 1;
        this.y += 1;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object representing the fired bullet.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current health of the tank.
     *
     * @return the health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health the new health points
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Sets the x coordinate of the tank.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Sets the y coordinate of the tank.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}