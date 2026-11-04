/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_DISTANCE = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor to create a new tank at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement - move right by default
        // In a full implementation, this would consider direction and obstacles
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object that can be added to the game.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        // In a real implementation, this would consider the tank's direction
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