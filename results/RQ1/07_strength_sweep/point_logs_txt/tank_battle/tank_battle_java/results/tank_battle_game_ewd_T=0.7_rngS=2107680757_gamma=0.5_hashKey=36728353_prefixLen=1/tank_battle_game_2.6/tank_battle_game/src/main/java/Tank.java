/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    /** The x coordinate of the tank */
    private int x;
    
    /** The y coordinate of the tank */
    private int y;
    
    /** The health of the tank */
    private int health;

    /**
     * Constructor for the Tank class.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }

    /**
     * Moves the tank by a fixed amount in both x and y directions.
     * In a real implementation, this would contain more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move 10 pixels in both directions
        this.x += 10;
        this.y += 10;
    }

    /**
     * Fires a bullet from the tank.
     * In a real implementation, this would create a bullet at the tank's position.
     *
     * @return a new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we're just returning a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}