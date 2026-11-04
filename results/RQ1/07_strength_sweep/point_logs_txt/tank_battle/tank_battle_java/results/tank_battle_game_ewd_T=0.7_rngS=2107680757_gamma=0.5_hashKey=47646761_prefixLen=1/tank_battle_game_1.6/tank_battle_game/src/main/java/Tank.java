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
     * Constructor for the Tank class.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;  // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would handle input and movement logic.
     */
    public void move() {
        // Simple movement logic - move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return The health value
     */
    public int getHealth() {
        return health;
    }
}