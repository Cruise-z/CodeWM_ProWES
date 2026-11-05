/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position coordinates
    private int x;
    private int y;
    
    // Tank's dimensions
    private int width;
    private int height;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
        this.width = 50;
        this.height = 50;
    }
    
    /**
     * Moves the tank to a new position.
     * In this simplified implementation, the tank moves right by 10 units.
     */
    public void move() {
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Simple implementation: create a bullet at the tank's position
        return new Bullet(this.x + this.width, this.y + this.height / 2);
    }
    
    /**
     * Gets the tank's current health.
     * 
     * @return Health points of the tank
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Gets the tank's x coordinate.
     * 
     * @return X coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the tank's y coordinate.
     * 
     * @return Y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the tank's width.
     * 
     * @return Width of the tank
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the tank's height.
     * 
     * @return Height of the tank
     */
    public int getHeight() {
        return this.height;
    }
}