/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 20;

    /**
     * Constructor initializes a bullet with given position.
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
     * In a real implementation, this would move in the bullet's direction.
     */
    public void move() {
        // Simplified movement - move upward (decrease y)
        this.y -= SPEED;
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