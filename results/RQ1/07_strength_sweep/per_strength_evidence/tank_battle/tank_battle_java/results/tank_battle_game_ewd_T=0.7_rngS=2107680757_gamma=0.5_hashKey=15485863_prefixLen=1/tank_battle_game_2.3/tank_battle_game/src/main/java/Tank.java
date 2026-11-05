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
     * Moves the tank based on its current direction.
     * In this simplified implementation, we just move the tank right.
     */
    public void move() {
        // Simple movement: move right
        this.x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2, 10);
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
     * @param health new health value for the tank
     */
    public void setHealth(int health) {
        this.health = health;
    }
}