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
     * Constructor for Tank.
     * Initializes tank at given position with default health.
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
     * Moves the tank to a new position.
     * In a real implementation, this would handle movement logic
     * including boundary checking and collision detection.
     */
    public void move() {
        // Simple movement - in a real game this would be more complex
        this.x += 10; // Move right by 10 units
        this.y += 10; // Move down by 10 units
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, null otherwise.
     *
     * @return Bullet object or null if firing fails
     */
    public Bullet fire() {
        // Create and return a new bullet at current tank position
        return new Bullet(this.x, this.y);
    }
    
    // Getters for tank properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getHealth() {
        return health;
    }
}