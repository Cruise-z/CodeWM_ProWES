/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position (x, y coordinates)
    private int x;
    private int y;
    
    // Tank's direction (in degrees)
    private int direction;
    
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
     * Moves the tank one step forward in its current direction.
     */
    public void move() {
        // Simple movement logic - move 10 pixels in current direction
        // In a real implementation, this would involve trigonometry for angle-based movement
        switch (direction) {
            case 0:  // Right
                x += 10;
                break;
            case 90: // Down
                y += 10;
                break;
            case 180: // Left
                x -= 10;
                break;
            case 270: // Up
                y -= 10;
                break;
        }
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // For simplicity, we'll create a bullet in the same direction as the tank
        // In a real implementation, this might depend on tank's orientation and weapon system
        return new Bullet(x, y, direction);
    }
    
    /**
     * Gets the tank's health.
     * 
     * @return current health points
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
        this.direction = direction % 360; // Ensure direction is within 0-359 range
    }
}