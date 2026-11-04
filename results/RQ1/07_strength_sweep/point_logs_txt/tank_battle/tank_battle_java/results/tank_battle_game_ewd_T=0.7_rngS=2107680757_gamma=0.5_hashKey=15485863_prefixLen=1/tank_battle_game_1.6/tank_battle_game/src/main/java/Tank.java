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
     * Constructor to create a tank at the specified position.
     * 
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by updating its position.
     * In this basic implementation, the tank moves diagonally.
     */
    public void move() {
        // Simple movement logic - move diagonally
        this.x += 5;
        this.y += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object fired from the tank's position
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Checks if the tank is still alive (health > 0).
     * 
     * @return true if tank is alive, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
    }
}