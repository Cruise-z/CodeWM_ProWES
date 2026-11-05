/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position
    private int x;
    private int y;
    
    // Tank's direction (in degrees)
    private int direction;
    
    // Tank's speed
    private static final int SPEED = 5;
    
    /**
     * Constructor to create a new tank at the specified position.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     */
    public Tank(int x, int y) {
        this.health = 100;
        this.x = x;
        this.y = y;
        this.direction = 0; // Facing right by default
    }
    
    /**
     * Moves the tank in its current direction.
     */
    public void move() {
        // Calculate new position based on direction and speed
        double radianDirection = Math.toRadians(direction);
        x += SPEED * Math.cos(radianDirection);
        y += SPEED * Math.sin(radianDirection);
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(x, y, direction);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the tank's health.
     *
     * @return current health points
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Gets the tank's x-coordinate.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the tank's y-coordinate.
     *
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the tank's direction.
     *
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
    
    /**
     * Sets the tank's direction.
     *
     * @param direction new direction in degrees
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
}