/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position coordinates
    private int x;
    private int y;
    
    // Tank's movement speed
    private static final int SPEED = 5;
    
    /**
     * Constructor to initialize a tank with given position.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;  // Default health
    }
    
    /**
     * Moves the tank in the current direction.
     * In a real implementation, this would handle input or AI movement.
     */
    public void move() {
        // Simple movement logic - move right by default
        this.x += SPEED;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return Current health points
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return X-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return Y-coordinate
     */
    public int getY() {
        return this.y;
    }
}