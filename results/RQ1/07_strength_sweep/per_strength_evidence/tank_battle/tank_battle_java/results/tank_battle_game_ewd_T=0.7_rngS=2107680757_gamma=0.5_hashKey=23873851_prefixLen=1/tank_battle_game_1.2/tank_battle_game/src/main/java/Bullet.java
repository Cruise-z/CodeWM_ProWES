/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet's position (x, y coordinates)
    private int x;
    private int y;
    
    // Bullet's direction (in degrees)
    private int direction;
    
    // Bullet's speed
    private int speed;
    
    /**
     * Constructor for Bullet.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param direction direction in degrees
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.speed = 20; // Default speed
    }
    
    /**
     * Moves the bullet one step forward in its current direction.
     */
    public void move() {
        // Move bullet based on its direction and speed
        switch (direction) {
            case 0:  // Right
                x += speed;
                break;
            case 90: // Down
                y += speed;
                break;
            case 180: // Left
                x -= speed;
                break;
            case 270: // Up
                y -= speed;
                break;
        }
    }
    
    /**
     * Gets the bullet's x coordinate.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the bullet's direction.
     * 
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
    
    /**
     * Gets the bullet's speed.
     * 
     * @return speed
     */
    public int getSpeed() {
        return speed;
    }
}