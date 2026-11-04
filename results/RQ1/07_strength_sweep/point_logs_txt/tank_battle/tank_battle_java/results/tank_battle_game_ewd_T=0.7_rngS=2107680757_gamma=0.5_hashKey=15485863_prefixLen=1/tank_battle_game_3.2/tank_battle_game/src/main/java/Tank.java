/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    
    /**
     * Constructor to create a tank at specified position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Move the tank by updating its position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement - in a real game this would be more sophisticated
        this.x += 5;  // Move right
        this.y += 5;  // Move down
    }
    
    /**
     * Fire a bullet from the tank.
     * 
     * @return Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }
    
    /**
     * Get the tank's x coordinate.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the tank's y coordinate.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the tank's health.
     * 
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Set the tank's health.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}