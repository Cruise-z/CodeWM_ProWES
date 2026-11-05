/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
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
     * Constructor for Tank class.
     * Initializes tank with given position and default health.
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
     * Moves the tank forward based on its current direction.
     */
    public void move() {
        // Simple movement logic - move 10 pixels in current direction
        // This is a simplified implementation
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
     * Returns a new bullet object or null if tank is out of ammo.
     *
     * @return Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simplified firing logic - create a bullet in the direction the tank is facing
        return new Bullet(x, y, direction);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the tank's current health.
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