/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int SIZE = 30;

    /**
     * Constructor for the Tank class.
     *
     * @param x initial x position
     * @param y initial y position
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank based on its current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * The bullet is created at the tank's current position.
     *
     * @return newly created Bullet object
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x + SIZE / 2, this.y + SIZE / 2);
    }

    /**
     * Gets the current x position of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y position of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the health of the tank.
     *
     * @return health points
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