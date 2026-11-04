/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    /** X coordinate of the tank's position */
    private int x;
    
    /** Y coordinate of the tank's position */
    private int y;
    
    /** Health points of the tank */
    private int health;
    
    /** Default constructor initializes tank at position (0, 0) with full health */
    public Tank() {
        this(0, 0);
    }
    
    /** 
     * Constructor that initializes tank at specified position with full health
     * 
     * @param x X coordinate of the tank's initial position
     * @param y Y coordinate of the tank's initial position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /** 
     * Move the tank one unit in the current direction
     * In a more complete implementation, this would handle direction and movement logic
     */
    public void move() {
        // Simple movement logic - moves right by 10 units
        this.x += 10;
    }
    
    /** 
     * Fire a bullet from the tank
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /** 
     * Get the current X position of the tank
     * 
     * @return X coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /** 
     * Get the current Y position of the tank
     * 
     * @return Y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /** 
     * Get the health points of the tank
     * 
     * @return Current health points
     */
    public int getHealth() {
        return this.health;
    }
    
    /** 
     * Set the health points of the tank
     * 
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}