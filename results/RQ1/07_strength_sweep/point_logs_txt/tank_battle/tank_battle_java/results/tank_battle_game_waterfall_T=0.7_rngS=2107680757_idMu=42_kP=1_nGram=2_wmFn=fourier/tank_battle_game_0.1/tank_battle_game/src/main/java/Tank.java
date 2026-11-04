/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default values
    private static final int DEFAULT_HEALTH = 100;
    private static final int DEFAULT_SPEED = 5;

    /**
     * Constructor to create a new tank at specified position.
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
     * Move the tank by its default speed in the current direction.
     * In a real implementation, this would be controlled by input.
     */
    public void move() {
        // Simple movement logic - moves right by default
        this.x += DEFAULT_SPEED;
    }

    /**
     * Fire a bullet from the tank.
     * Returns a new bullet object that can be added to the game.
     *
     * @return Bullet fired from this tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Get the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Set the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}