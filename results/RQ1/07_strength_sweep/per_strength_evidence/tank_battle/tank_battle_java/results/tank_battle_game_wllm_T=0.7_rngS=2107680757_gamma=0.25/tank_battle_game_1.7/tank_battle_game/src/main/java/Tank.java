/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank with given coordinates.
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
     * Move the tank one step in its current direction.
     * This is a simplified implementation - in a real game this would involve
     * more complex movement logic including direction tracking.
     */
    public void move() {
        // Simple movement logic - move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fire a bullet from the tank.
     * 
     * @return Bullet object if successful, null if no bullet can be fired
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
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}