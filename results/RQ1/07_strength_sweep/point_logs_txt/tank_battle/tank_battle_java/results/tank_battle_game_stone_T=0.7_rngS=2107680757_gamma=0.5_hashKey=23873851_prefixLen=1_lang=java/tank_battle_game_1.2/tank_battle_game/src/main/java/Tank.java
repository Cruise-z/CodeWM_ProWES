/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for Tank.
     * Initializes tank at given position with default health.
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
     * In a real implementation, this would contain movement logic
     * based on input or AI behavior.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fire a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object or null if unable to fire
     */
    public Bullet fire() {
        // For now, we'll just create a bullet at current tank position
        // In a more complex implementation, this might check ammo, cooldown, etc.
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