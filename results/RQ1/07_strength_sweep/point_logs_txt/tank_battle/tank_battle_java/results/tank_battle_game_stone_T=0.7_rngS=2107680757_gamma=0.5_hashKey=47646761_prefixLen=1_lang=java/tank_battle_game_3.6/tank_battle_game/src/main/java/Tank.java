/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    /** The x-coordinate of the tank's position */
    private int x;
    
    /** The y-coordinate of the tank's position */
    private int y;
    
    /** The health points of the tank */
    private int health;
    
    /** The speed at which the tank moves */
    private static final int SPEED = 5;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by its speed in the current direction.
     * In a real implementation, this would include direction logic.
     */
    public void move() {
        // Simple movement - move right
        this.x += SPEED;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we'll create a bullet at the tank's position
        // In a real implementation, this would depend on direction and cooldown
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health points of the tank.
     * 
     * @return The health points
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health points of the tank.
     * 
     * @param health The new health points
     */
    public void setHealth(int health) {
        this.health = health;
    }
}