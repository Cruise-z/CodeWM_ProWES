/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement based on its direction and speed.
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
     * @param direction direction in degrees
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.speed = 10;
    }
    
    /**
     * Move the bullet based on its current direction.
     */
    public void move() {
        // Move the bullet according to its direction and speed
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
     * Get the bullet's x coordinate.
     *
     * @return current x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Set the bullet's x coordinate.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Get the bullet's y coordinate.
     *
     * @return current y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Set the bullet's y coordinate.
     *
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Get the bullet's direction.
     *
     * @return current direction in degrees
     */
    public int getDirection() {
        return direction;
    }
    
    /**
     * Set the bullet's direction.
     *
     * @param direction new direction in degrees
     */
    public void setDirection(int direction) {
        this.direction = direction;
    }
}