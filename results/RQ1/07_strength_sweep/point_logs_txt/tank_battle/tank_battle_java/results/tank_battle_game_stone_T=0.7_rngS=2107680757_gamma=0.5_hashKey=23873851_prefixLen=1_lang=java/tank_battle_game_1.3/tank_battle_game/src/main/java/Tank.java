/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor for Tank.
     * Initializes tank at given position with full health.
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
     * Move the tank in the current direction.
     * This method updates the tank's position.
     */
    public void move() {
        // In a real implementation, this would include movement logic
        // For now, we'll just print a message to indicate movement
        System.out.println("Tank moved to (" + x + ", " + y + ")");
    }

    /**
     * Fire a bullet from the tank.
     * Returns a new bullet if successful, otherwise returns null.
     *
     * @return Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // In a real implementation, this would create and return a bullet
        // For now, we'll just return null to indicate no bullet creation
        return null;
    }

    /**
     * Get the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Get the current health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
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