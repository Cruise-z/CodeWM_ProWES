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

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x the initial x coordinate of the bullet
     * @param y the initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement - move right for demonstration
        this.x += SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}