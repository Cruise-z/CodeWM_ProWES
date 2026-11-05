/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and positioning.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants
    private static final int MOVE_DISTANCE = 15;

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x X-coordinate of the bullet's initial position
     * @param y Y-coordinate of the bullet's initial position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * In a full implementation, this would handle directional movement.
     */
    public void move() {
        // Simple movement - move right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Gets the X-coordinate of the bullet's position.
     *
     * @return X-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y-coordinate of the bullet's position.
     *
     * @return Y-coordinate
     */
    public int getY() {
        return this.y;
    }
}