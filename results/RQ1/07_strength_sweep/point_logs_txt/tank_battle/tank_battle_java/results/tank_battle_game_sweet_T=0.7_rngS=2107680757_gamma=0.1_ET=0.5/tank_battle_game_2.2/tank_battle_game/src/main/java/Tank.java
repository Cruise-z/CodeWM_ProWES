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
    private static final int SPEED = 5;
    private static final int INITIAL_HEALTH = 10;

    /**
     * Constructor to initialize a tank with position and health.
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
     * Default constructor that creates a tank at origin with default health.
     */
    public Tank() {
        this(0, 0, INITIAL_HEALTH);
    }

    /**
     * Moves the tank based on its current direction.
     * In a real implementation, this would handle direction and movement logic.
     */
    public void move() {
        // Simple movement logic - moving right for demonstration
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object or null if firing is not possible
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return health points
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