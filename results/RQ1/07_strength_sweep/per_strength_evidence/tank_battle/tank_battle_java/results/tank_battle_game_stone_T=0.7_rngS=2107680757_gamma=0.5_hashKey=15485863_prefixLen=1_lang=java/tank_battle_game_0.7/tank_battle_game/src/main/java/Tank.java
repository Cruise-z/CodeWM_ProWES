/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing logic.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for Tank.
     * Initializes tank at specified position with default health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would contain movement logic
     * such as checking boundaries and updating position.
     */
    public void move() {
        // Simple movement logic - moves right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if firing is successful, otherwise null.
     *
     * @return Bullet object or null if unable to fire
     */
    public Bullet fire() {
        // Simple firing logic - creates a bullet in front of the tank
        return new Bullet(x + 30, y + 15); // Position bullet in front of tank
    }
    
    // Getters for tank properties
    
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
     * Gets the current health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
    }
}