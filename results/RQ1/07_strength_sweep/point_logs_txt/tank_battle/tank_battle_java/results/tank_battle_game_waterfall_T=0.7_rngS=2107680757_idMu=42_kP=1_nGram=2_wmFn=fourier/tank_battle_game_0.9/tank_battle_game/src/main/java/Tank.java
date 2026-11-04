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
    private static final int DEFAULT_HEALTH = 10;

    /**
     * Constructor to initialize a tank with specified position and health.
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
     * Default constructor to initialize a tank at position (0, 0) with default health.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple firing logic - creates a bullet in front of the tank
        return new Bullet(this.x + 20, this.y + 10);
    }

    /**
     * Reduces the tank's health when it takes damage.
     * 
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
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
}