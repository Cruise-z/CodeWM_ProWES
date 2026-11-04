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
     * Constructor to initialize a tank with given position.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank by a fixed amount in the current direction.
     * This is a simplified implementation - in a real game this would
     * involve more complex movement logic.
     */
    public void move() {
        // Simple movement: move right by 10 units
        x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * In a real implementation, this would create a bullet at the tank's position
     * and set its initial velocity/direction.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(x, y);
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
}