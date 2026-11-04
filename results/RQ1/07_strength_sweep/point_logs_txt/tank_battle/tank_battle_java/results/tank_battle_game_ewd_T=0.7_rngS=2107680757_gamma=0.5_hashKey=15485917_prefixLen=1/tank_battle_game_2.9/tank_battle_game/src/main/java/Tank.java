/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    /** Health points of the tank */
    private int health;
    
    /** X coordinate of the tank's position */
    private int x;
    
    /** Y coordinate of the tank's position */
    private int y;
    
    /** Direction the tank is facing (in degrees) */
    private int direction;
    
    /** Speed of the tank movement */
    private static final int SPEED = 5;
    
    /** Default constructor initializes tank at position (0, 0) with full health */
    public Tank() {
        this(0, 0);
    }
    
    /** 
     * Constructor that initializes tank at specified position with full health
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
        this.direction = 0; // Facing right by default
    }
    
    /** 
     * Move the tank forward based on its current direction
     */
    public void move() {
        // Calculate new position based on direction and speed
        double radians = Math.toRadians(direction);
        x += Math.cos(radians) * SPEED;
        y += Math.sin(radians) * SPEED;
    }
    
    /** 
     * Fire a bullet from the tank
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this would create a bullet at the tank's position
        // and direction, but for simplicity we'll just return a new bullet
        return new Bullet(x, y, direction);
    }
    
    /** 
     * Get the current health of the tank
     * 
     * @return current health points
     */
    public int getHealth() {
        return health;
    }
    
    /** 
     * Set the health of the tank
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /** 
     * Get the x coordinate of the tank
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Get the y coordinate of the tank
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Set the direction of the tank
     * 
     * @param direction new direction in degrees
     */
    public void setDirection(int direction) {
        this.direction = direction % 360; // Keep direction within 0-359 range
    }
    
    /** 
     * Get the direction of the tank
     * 
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
}