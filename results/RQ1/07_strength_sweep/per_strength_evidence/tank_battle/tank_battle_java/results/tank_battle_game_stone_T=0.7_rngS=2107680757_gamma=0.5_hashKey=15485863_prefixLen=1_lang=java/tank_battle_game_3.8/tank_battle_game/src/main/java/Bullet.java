/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement based on direction and speed.
 */
public class Bullet {
    // Bullet's position
    private int x;
    private int y;
    
    // Bullet's direction (in degrees)
    private int direction;
    
    // Bullet's speed
    private int speed;
    
    /**
     * Constructor to create a new bullet at specified position and direction.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param direction direction in degrees (0, 90, 180, 270)
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.speed = 10;
    }
    
    /**
     * Moves the bullet based on its current direction and speed.
     */
    public void move() {
        // Move the bullet in the direction it was fired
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