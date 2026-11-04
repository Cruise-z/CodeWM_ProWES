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
    private int speed;
    
    /**
     * Constructor to create a new tank at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
        this.direction = 0;
        this.speed = 5;
    }
    
    /**
     * Move the tank based on its current direction.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        // For now, we just move in the direction the tank is facing
        switch (direction) {
            case 0: // Up
                y -= speed;
                break;
            case 90: // Right
                x += speed;
                break;
            case 180: // Down
                y += speed;
                break;
            case 270: // Left
                x -= speed;
                break;
        }
    }
    
    /**
     * Fire a bullet from the tank.
     *
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet in front of the tank
        int bulletX = x;
        int bulletY = y;
        
        switch (direction) {
            case 0: // Up
                bulletY -= 10;
                break;
            case 90: // Right
                bulletX += 10;
                break;
            case 180: // Down
                bulletY += 10;
                break;
            case 270: // Left
                bulletX -= 10;
                break;
        }
        
        return new Bullet(bulletX, bulletY, direction);
    }
    
    /**
     * Get the tank's health.
     *
     * @return current health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Set the tank's health.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Get the tank's x coordinate.
     *
     * @return current x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Set the tank's x coordinate.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Get the tank's y coordinate.
     *
     * @return current y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Set the tank's y coordinate.
     *
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Get the tank's direction.
     *
     * @return current direction in degrees
     */
    public int getDirection() {
        return direction;
    }
    
    /**
     * Set the tank's direction.
     *
     * @param direction new direction in degrees
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
}