/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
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
     * @param direction direction in which the bullet is fired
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
        // Move the bullet based on its direction and speed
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
    
    // Getters
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getDirection() {
        return direction;
    }
}