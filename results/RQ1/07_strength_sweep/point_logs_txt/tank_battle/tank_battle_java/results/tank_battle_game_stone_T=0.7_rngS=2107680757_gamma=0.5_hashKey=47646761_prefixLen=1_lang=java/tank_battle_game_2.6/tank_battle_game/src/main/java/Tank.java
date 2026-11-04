/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    /**
     * Constructor for the Tank class.
     * 
     * @param x Initial x position of the tank
     * @param y Initial y position of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;  // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would move based on input or AI logic.
     */
    public void move() {
        // Simple movement - move right by 10 pixels
        x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x position of the tank.
     * 
     * @return The x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the tank.
     * 
     * @return The y position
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