/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank position and properties
    private int x;
    private int y;
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    
    /**
     * Constructor to initialize a tank with given position and health.
     * 
     * @param x initial x-coordinate of the tank
     * @param y initial y-coordinate of the tank
     * @param health initial health of the tank
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }
    
    /**
     * Moves the tank in the current direction.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement - move right
        this.x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }
    
    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}