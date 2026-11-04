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
     * Constructor initializes a tank at the specified position with full health.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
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
     * The bullet is fired in the direction the tank is facing.
     *
     * @return a new Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(x, y);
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