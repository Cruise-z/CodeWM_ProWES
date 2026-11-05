/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank at the specified position with default health.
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
     * For simplicity, this implementation moves the tank right.
     */
    public void move() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Makes the tank fire a bullet.
     * 
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Simple implementation - fire bullet to the right
        return new Bullet(this.x + 20, this.y + 10);
    }

    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return Health value
     */
    public int getHealth() {
        return health;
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