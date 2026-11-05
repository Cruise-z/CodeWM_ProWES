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
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;
    
    /**
     * Constructor for Tank class.
     * Initializes tank at specified position with full health.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank in the game world.
     * In a real implementation, this would handle input and movement logic.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        // For now, we'll just move the tank slightly
        this.x += 5;
        this.y += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return x-coordinate of the tank
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return y-coordinate of the tank
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return health of the tank
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health New health value for the tank
     */
    public void setHealth(int health) {
        this.health = health;
    }
}