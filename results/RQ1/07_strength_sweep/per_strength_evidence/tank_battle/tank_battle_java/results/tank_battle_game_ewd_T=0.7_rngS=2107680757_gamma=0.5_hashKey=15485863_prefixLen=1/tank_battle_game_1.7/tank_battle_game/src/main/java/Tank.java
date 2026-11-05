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
     * Constructor to initialize a tank with specified position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }
    
    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would include more complex movement logic.
     */
    public void move() {
        // Simple movement: move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank's position.
     * 
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return health points
     */
    public int getHealth() {
        return health;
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