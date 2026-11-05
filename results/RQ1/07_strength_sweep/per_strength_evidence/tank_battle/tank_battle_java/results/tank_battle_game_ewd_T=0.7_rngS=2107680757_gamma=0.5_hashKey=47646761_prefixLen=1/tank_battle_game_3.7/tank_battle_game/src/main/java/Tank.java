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
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank by one unit in the current direction.
     * In a simplified implementation, this moves the tank upwards.
     */
    public void move() {
        // Simple movement: move up by 10 units
        this.y -= 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object fired from the tank's position
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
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
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }
}