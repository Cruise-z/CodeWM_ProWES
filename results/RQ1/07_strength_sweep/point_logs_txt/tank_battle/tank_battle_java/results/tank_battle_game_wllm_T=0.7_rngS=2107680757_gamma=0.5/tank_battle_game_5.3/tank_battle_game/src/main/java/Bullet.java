/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants
    private static final int MOVE_DISTANCE = 15;

    /**
     * Constructor to create a new bullet at the specified position.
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
     * This is a simple implementation - in a full game this would involve
     * more complex movement logic (e.g., direction-based movement).
     */
    public void move() {
        // Simple movement logic - moving right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Gets the current X-coordinate of the bullet.
     * 
     * @return X-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current Y-coordinate of the bullet.
     * 
     * @return Y-coordinate
     */
    public int getY() {
        return this.y;
    }
}