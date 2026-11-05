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
     * @param x initial x position
     * @param y initial y position
     * @param health initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Default constructor for the Tank class.
     * Initializes tank with default values.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank based on its current direction.
     * In a real implementation, this would handle input and movement logic.
     */
    public void move() {
        // Simple movement logic - moves right by default
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return newly created bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x position of the tank.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the tank.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return health;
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