/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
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
     * Constructor for Tank.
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
     * Moves the tank in its current direction.
     */
    public void move() {
        // Simple movement logic - in a real implementation,
        // this would involve more complex physics or pathfinding
        switch (direction) {
            case 0: // Right
                x += SPEED;
                break;
            case 90: // Up
                y -= SPEED;
                break;
            case 180: // Left
                x -= SPEED;
                break;
            case 270: // Down
                y += SPEED;
                break;
        }
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // In a more complex implementation, this might check
        // ammo, cooldown, etc. For now, just create a bullet
        // at the tank's position in its current direction
        return new Bullet(x, y, direction);
    }
    
    /**
     * Gets the tank's current health.
     * 
     * @return health points
     */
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
    
    /**
     * Gets the tank's x coordinate.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the tank's y coordinate.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the tank's position.
     * 
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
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
        this.direction = direction % 360;
    }
}