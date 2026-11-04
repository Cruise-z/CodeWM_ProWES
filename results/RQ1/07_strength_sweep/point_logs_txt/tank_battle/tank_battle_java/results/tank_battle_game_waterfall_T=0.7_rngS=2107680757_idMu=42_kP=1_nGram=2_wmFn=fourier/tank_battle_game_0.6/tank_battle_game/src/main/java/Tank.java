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
     * Constructor for Tank class.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * In this basic implementation, tank moves randomly within map boundaries.
     */
    public void move() {
        // Simple movement logic - move randomly within some bounds
        // In a real game, this would be more sophisticated
        this.x += (int)(Math.random() * 10) - 5; // Move between -5 and 5 pixels
        this.y += (int)(Math.random() * 10) - 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Basic firing logic - create a bullet at current tank position
        // In a real game, this might depend on cooldown or other factors
        return new Bullet(x, y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return The health value
     */
    public int getHealth() {
        return health;
    }
}