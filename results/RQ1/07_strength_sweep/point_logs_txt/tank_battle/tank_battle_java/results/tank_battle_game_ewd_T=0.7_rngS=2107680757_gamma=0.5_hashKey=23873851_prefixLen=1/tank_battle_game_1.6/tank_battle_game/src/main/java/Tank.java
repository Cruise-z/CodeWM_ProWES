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
        // Simple movement logic - moving 10 pixels in current direction
        // In a real implementation, this would involve trigonometry
        // For simplicity, we're assuming 4 directions: 0=right, 90=up, 180=left, 270=down
        switch (direction) {
            case 0: // Right
                x += 10;
                break;
            case 90: // Up
                y -= 10;
                break;
            case 180: // Left
                x -= 10;
                break;
            case 270: // Down
                y += 10;
                break;
        }
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this would create a bullet at the tank's position
        // and with the tank's direction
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
    
    /**
     * Reduces the tank's health when hit.
     * 
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}