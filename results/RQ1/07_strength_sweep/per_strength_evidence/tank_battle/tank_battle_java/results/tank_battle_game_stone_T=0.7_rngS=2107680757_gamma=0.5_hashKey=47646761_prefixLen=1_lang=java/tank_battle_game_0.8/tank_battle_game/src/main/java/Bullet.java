/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle within the game world.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int MOVE_DISTANCE = 15;

    /**
     * Constructor to create a new bullet at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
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
        // Simple movement - move right by default
        // In a full implementation, this would consider direction
        this.x += MOVE_DISTANCE;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}