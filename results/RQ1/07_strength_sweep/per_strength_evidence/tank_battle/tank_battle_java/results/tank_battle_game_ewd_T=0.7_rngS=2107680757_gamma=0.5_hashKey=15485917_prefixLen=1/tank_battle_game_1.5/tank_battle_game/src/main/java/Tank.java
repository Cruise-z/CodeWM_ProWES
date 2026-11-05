/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for Tank class.
     * Initializes tank position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * This is a simplified implementation that moves the tank by 10 units in each direction.
     */
    public void move() {
        // Move tank by 10 units in random direction (simplified)
        this.x += 10;
        this.y += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if firing is successful, otherwise returns null.
     *
     * @return Bullet object or null if unable to fire
     */
    public Bullet fire() {
        // Simplified firing logic - create a bullet at current tank position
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