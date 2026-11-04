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
     * Constructor for Tank class.
     * Initializes tank at specified position with full health.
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
     * In a real implementation, this would include movement logic
     * like checking boundaries or obstacles.
     */
    public void move() {
        // Simple movement logic - move right by 1 unit
        this.x += 1;
    }
    
    /**
     * Makes the tank fire a bullet.
     * Creates and returns a new bullet at the tank's current position.
     *
     * @return Bullet object fired by the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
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
}