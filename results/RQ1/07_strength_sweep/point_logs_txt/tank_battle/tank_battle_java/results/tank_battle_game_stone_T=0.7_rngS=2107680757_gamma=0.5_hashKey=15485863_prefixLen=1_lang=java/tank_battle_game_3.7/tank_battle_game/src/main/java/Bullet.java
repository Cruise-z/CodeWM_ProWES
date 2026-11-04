/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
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
     * Constructor to create a new bullet at the specified position and direction.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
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
        // Calculate new position based on direction and speed
        double radianDirection = Math.toRadians(direction);
        x += SPEED * Math.cos(radianDirection);
        y += SPEED * Math.sin(radianDirection);
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the bullet's x-coordinate.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the bullet's y-coordinate.
     *
     * @return y-coordinate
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