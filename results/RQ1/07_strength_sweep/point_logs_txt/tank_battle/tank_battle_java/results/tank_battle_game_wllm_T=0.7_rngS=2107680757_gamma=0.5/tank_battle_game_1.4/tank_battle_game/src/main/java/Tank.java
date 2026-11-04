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
     * This is a placeholder implementation - actual movement logic would depend
     * on game mechanics (e.g., input handling, AI, etc.)
     */
    public void move() {
        // Simple movement logic - move right by 1 unit
        this.x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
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