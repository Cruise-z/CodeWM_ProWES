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
     * Moves the tank by a fixed amount in the current direction.
     * This is a simplified implementation for demonstration purposes.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        x += 10;
    }
    
    /**
     * Fires a bullet from the tank's position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x, y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
    }
}