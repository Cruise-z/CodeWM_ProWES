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
     * Constructor initializes a tank with default position.
     */
    public Tank() {
        this(0, 0);
    }
    
    /**
     * Constructor initializes a tank at specified position.
     * 
     * @param x X coordinate of the tank's position
     * @param y Y coordinate of the tank's position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }
    
    /**
     * Moves the tank one step in the current direction.
     * This is a simplified implementation for the game.
     */
    public void move() {
        // In a real implementation, this would handle movement logic
        // For now, we'll just simulate movement by increasing position
        this.x += MOVE_DISTANCE;
        this.y += MOVE_DISTANCE;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this would create and return a bullet
        // For this example, we'll return a new bullet with current position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return X coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return Y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return Health points of the tank
     */
    public int getHealth() {
        return this.health;
    }
}