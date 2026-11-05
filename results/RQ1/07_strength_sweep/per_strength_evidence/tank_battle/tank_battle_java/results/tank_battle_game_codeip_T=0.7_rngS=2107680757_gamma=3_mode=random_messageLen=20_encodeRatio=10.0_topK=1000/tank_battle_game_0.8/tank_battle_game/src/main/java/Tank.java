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
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would include more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 10 units
        x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * In a real implementation, this would create a bullet at the tank's position.
     *
     * @return a new bullet instance
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(x, y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate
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