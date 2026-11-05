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
     * Constructor for Tank class.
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
     * In a more complex implementation, this could involve physics or pathfinding.
     */
    public void move() {
        // Simple movement - move right by 10 pixels
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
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
    
    /**
     * Sets the tank's health.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}