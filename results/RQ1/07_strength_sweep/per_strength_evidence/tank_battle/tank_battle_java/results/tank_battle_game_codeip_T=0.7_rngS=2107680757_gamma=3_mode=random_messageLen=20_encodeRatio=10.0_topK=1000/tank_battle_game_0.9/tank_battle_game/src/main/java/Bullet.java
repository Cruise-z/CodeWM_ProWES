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
    private static final int SPEED = 20;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet with given position and direction.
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
     * Moves the bullet forward based on its current direction and speed.
     */
    public void move() {
        // Move bullet based on its direction and speed
        switch (direction) {
            case 0:  // Right
                x += SPEED;
                break;
            case 90: // Down
                y += SPEED;
                break;
            case 180: // Left
                x -= SPEED;
                break;
            case 270: // Up
                y -= SPEED;
                break;
        }
    }
    
    // Getters for bullet properties
    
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