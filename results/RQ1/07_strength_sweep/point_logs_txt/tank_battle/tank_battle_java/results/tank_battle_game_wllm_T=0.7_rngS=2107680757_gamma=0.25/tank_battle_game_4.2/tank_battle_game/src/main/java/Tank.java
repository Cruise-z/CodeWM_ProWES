/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;
    
    /**
     * Constructor initializes a tank at the specified position.
     * 
     * @param x The initial x coordinate of the tank
     * @param y The initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }
    
    /**
     * Moves the tank one step in the current direction.
     * In a real implementation, this would involve direction tracking,
     * but for simplicity, we're moving right by default.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Makes the tank fire a bullet.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Simple firing logic - create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Reduces the tank's health when it takes damage.
     */
    public void takeDamage() {
        this.health -= 10;
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return The health value
     */
    public int getHealth() {
        return this.health;
    }
}