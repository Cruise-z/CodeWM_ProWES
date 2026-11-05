/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor for the Bullet class.
     * Initializes the bullet with given coordinates.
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
     * This updates the bullet's position based on its current direction.
     */
    public void move() {
        // Simple movement - in a real game this would include direction and collision detection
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