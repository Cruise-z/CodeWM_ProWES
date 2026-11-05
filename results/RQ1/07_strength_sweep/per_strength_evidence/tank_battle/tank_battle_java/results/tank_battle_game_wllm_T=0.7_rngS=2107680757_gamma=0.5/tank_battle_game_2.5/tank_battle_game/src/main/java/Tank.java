/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for the Tank class.
     * Initializes the tank with specified position and default health.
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
     * This is a simple implementation that moves the tank by 10 units in a fixed direction.
     * In a real game, this would likely be controlled by input.
     */
    public void move() {
        // Simple movement logic - move right by 10 units each time
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Creates and returns a new bullet at the current tank position.
     *
     * @return A new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     *
     * @return The x-coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     *
     * @return The y-coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return The health points of the tank
     */
    public int getHealth() {
        return this.health;
    }
}