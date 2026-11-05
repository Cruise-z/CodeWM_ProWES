/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int INITIAL_HEALTH = 100;

    /**
     * Constructor initializes a tank at the specified position with default health.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = INITIAL_HEALTH;
    }

    /**
     * Moves the tank by its speed in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement logic - moves right for demonstration
        this.x += SPEED;
    }

    /**
     * Makes the tank fire a bullet.
     * 
     * @return a new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    // Getters for tank properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }
    
    // Setter for health (used for damage)
    public void setHealth(int health) {
        this.health = health;
    }
}