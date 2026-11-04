/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing functionality.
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
     * Constructor for the Tank class.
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
     * Moves the tank one step in its current direction.
     * In a real implementation, this would consider direction and map boundaries.
     */
    public void move() {
        // Simple movement - move right
        this.x += MOVE_DISTANCE;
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
     * Gets the health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
}