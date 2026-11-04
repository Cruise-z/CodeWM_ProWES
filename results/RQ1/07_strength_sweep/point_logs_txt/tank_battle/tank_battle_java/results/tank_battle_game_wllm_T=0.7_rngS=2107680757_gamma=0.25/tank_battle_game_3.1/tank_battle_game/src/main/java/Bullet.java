/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * This is a simplified implementation - in a real game this would involve
     * more complex movement logic including direction.
     */
    public void move() {
        // Simple movement logic - move upward (negative y direction)
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }
}