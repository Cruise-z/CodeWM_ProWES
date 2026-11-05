/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor initializes a tank with given position.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;  // Default health
    }
    
    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would include movement logic
     * based on input or AI behavior.
     */
    public void move() {
        // Simple movement - move right by 1 unit
        x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet instance with initial position at tank's location.
     *
     * @return a new Bullet instance
     */
    public Bullet fire() {
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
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
}