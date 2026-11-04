/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int SPEED = 10;

    /**
     * Constructor to initialize a bullet at a given position.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet forward.
     * This is a simplified implementation that moves the bullet upward.
     */
    public void move() {
        // Move upward (negative y direction)
        this.y -= SPEED;
    }

    /**
     * Get the current x coordinate of the bullet.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the current y coordinate of the bullet.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}