/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default tank size
    private static final int TANK_WIDTH = 40;
    private static final int TANK_HEIGHT = 40;
    
    /**
     * Constructor to initialize a tank at a specific position.
     * 
     * @param x X-coordinate of the tank's position
     * @param y Y-coordinate of the tank's position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Move the tank one step in the current direction.
     * This is a simplified implementation for demonstration purposes.
     */
    public void move() {
        // Simple movement logic - move right by 10 pixels
        this.x += 10;
    }
    
    /**
     * Fire a bullet from the tank.
     * 
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + TANK_WIDTH / 2, this.y + TANK_HEIGHT / 2);
    }
    
    /**
     * Get the tank's current x-coordinate.
     * 
     * @return X-coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the tank's current y-coordinate.
     * 
     * @return Y-coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the tank's health.
     * 
     * @return Current health points
     */
    public int getHealth() {
        return this.health;
    }
}