/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;
    
    /**
     * Constructor initializes a tank with default position and health.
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
     * This is a simplified movement implementation.
     */
    public void move() {
        // Simple movement logic - move right by default
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Fire a bullet from the tank.
     * 
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Get the current x coordinate of the tank.
     * 
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the current y coordinate of the tank.
     * 
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the current health of the tank.
     * 
     * @return The health value
     */
    public int getHealth() {
        return this.health;
    }
}