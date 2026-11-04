/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int SPEED = 10;
    private static final int SIZE = 5;

    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward in its current direction.
     * This implementation moves the bullet upward (negative y direction).
     */
    public void move() {
        // Move bullet upward (assuming y increases downward in screen coordinates)
        y -= SPEED;
    }

    /**
     * Gets the current x-coordinate of the bullet.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the bullet.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the size of the bullet.
     * 
     * @return size of the bullet
     */
    public int getSize() {
        return SIZE;
    }
}