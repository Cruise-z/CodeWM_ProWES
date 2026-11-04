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
     * Constructor to initialize a tank with given position.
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
     * Move the tank to a new position.
     * In a real implementation, this would include movement logic
     * like checking boundaries or obstacles.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += 5;
    }
    
    /**
     * Fire a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object or null if firing fails
     */
    public Bullet fire() {
        // Simple firing logic - create a bullet at current position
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
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
}