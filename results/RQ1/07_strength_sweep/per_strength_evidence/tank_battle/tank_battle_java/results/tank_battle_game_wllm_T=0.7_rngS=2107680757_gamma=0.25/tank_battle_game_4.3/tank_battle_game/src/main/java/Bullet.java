/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet one step forward.
     * This implementation moves the bullet upwards (negative y direction).
     */
    public void move() {
        // Move bullet upwards
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Get the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}