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
    private static final int MAX_HEALTH = 10;

    /**
     * Constructor initializes a tank with given position and health.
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
     * Moves the tank based on its current direction.
     * In a real implementation, this would consider direction.
     * For now, moves randomly within map boundaries.
     */
    public void move() {
        // Simple movement logic - move randomly within map boundaries
        // In a real game, this would be more sophisticated
        this.x += (int)(Math.random() * SPEED * 2) - SPEED;
        this.y += (int)(Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fires a bullet from the tank's position.
     * 
     * @return newly created Bullet object
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x, y);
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
     * @return health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Reduces the tank's health when it gets hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}