/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet's position
    private int x;
    private int y;
    
    // Bullet's direction (in degrees)
    private int direction;
    
    // Bullet's speed
    private static final int SPEED = 10;
    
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
    }
    
    /**
     * Moves the bullet in its current direction.
     */
    public void move() {
        // Simple movement logic - move the bullet based on its direction and speed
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
}