/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing functionality.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Default constructor for the Tank class.
     * Initializes tank at the specified position with full health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Full health by default
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would include more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 1 unit
        x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * The bullet is created at the tank's current position.
     *
     * @return the newly created bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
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
}