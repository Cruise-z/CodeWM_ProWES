/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;
    
    /**
     * Constructor to create a tank at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }
    
    /**
     * Move the tank in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement - move right
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Fire a bullet from the tank.
     * 
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Get the current health of the tank.
     *
     * @return current health value
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Set the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Get the x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}