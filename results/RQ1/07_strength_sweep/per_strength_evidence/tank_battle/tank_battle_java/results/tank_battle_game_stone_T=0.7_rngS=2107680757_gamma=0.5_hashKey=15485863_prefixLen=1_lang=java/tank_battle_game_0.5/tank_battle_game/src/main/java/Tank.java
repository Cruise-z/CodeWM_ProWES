/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    
    /**
     * Constructor to create a tank at specified position.
     * 
     * @param x X coordinate of the tank's position
     * @param y Y coordinate of the tank's position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank based on its current direction.
     * In a simplified implementation, this moves the tank randomly.
     */
    public void move() {
        // Simple random movement for demonstration
        // In a real game, this would be controlled by input or AI
        this.x += (int)(Math.random() * 10) - 5; // Random movement between -5 and 5
        this.y += (int)(Math.random() * 10) - 5;
    }
    
    /**
     * Makes the tank fire a bullet.
     * 
     * @return Bullet object fired by the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        // In a real implementation, this might consider tank direction
        return new Bullet(x + WIDTH/2, y + HEIGHT/2);
    }
    
    /**
     * Gets the X coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return Health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}