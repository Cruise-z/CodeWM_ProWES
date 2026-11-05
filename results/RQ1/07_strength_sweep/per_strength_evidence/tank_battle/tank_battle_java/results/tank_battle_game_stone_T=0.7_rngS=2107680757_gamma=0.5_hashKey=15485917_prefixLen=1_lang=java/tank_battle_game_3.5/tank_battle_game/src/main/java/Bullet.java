/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor for the Bullet class.
     * Initializes a bullet at the specified position.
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
     * This is a simplified implementation - in a real game this would consider
     * direction and velocity.
     */
    public void move() {
        // Simplified movement - move upward (negative y direction)
        this.y -= MOVE_DISTANCE;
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