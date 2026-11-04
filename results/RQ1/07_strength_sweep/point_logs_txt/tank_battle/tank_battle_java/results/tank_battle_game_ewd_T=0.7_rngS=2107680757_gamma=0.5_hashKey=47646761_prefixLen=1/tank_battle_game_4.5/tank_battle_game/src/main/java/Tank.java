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
    
    /**
     * Constructor for the Tank class.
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
     * In a real implementation, this would handle tank movement based on input.
     */
    public void move() {
        // Simple movement - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object fired from the tank, or null if unable to fire
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
}