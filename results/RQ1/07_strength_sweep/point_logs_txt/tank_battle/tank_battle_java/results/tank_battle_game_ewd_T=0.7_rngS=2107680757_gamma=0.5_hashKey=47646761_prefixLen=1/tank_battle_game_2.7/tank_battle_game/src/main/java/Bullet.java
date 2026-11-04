/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    
    // Bullet properties
    private int x;
    private int y;
    private int directionX;
    private int directionY;
    private int speed;
    
    /**
     * Constructor for the Bullet class.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param directionX X component of bullet direction
     * @param directionY Y component of bullet direction
     */
    public Bullet(int x, int y, int directionX, int directionY) {
        this.x = x;
        this.y = y;
        this.directionX = directionX;
        this.directionY = directionY;
        this.speed = 5; // Default speed
    }
    
    /**
     * Moves the bullet based on its direction and speed.
     */
    public void move() {
        x += directionX * speed;
        y += directionY * speed;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the direction x component of the bullet.
     * 
     * @return Direction x component
     */
    public int getDirectionX() {
        return directionX;
    }
    
    /**
     * Gets the direction y component of the bullet.
     * 
     * @return Direction y component
     */
    public int getDirectionY() {
        return directionY;
    }
    
    /**
     * Gets the speed of the bullet.
     * 
     * @return Speed value
     */
    public int getSpeed() {
        return speed;
    }
}