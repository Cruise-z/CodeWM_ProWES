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
     * @param x x-coordinate of the tank's initial position
     * @param y y-coordinate of the tank's initial position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
        this.direction = 0; // Facing right by default
    }
    
    /** 
     * Moves the tank forward based on its current direction
     */
    public void move() {
        // Calculate new position based on direction and speed
        double radians = Math.toRadians(direction);
        x += Math.cos(radians) * SPEED;
        y += Math.sin(radians) * SPEED;
    }
    
    /** 
     * Fires a bullet from the tank
     * @return Bullet object that was fired
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position and direction
        return new Bullet(x, y, direction);
    }
    
    /** 
     * Gets the current health of the tank
     * @return health points
     */
    public int getHealth() {
        return health;
    }
    
    /** 
     * Sets the health of the tank
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /** 
     * Gets the x-coordinate of the tank's position
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Gets the y-coordinate of the tank's position
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Gets the direction the tank is facing
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
    
    /** 
     * Sets the direction the tank is facing
     * @param direction new direction in degrees
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
}