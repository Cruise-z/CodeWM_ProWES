/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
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
     * In a real implementation, this would contain more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move right by 1 unit
        x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return x-coordinate of the tank
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return y-coordinate of the tank
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return health of the tank
     */
    public int getHealth() {
        return health;
    }
}