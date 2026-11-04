/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor for the Tank class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Default constructor for the Tank class.
     * Initializes tank at position (0, 0) with default health.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank in the current direction.
     * This implementation moves the tank up by default.
     */
    public void move() {
        // Move tank up by SPEED amount
        this.y -= SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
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
     * @return health value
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
        this.health = health;
    }
}