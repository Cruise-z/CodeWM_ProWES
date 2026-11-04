/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int SIZE = 5;

    /**
     * Constructor for the Bullet class.
     * Initializes bullet position.
     *
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward based on its current direction.
     * This implementation moves the bullet upward (negative y direction).
     */
    public void move() {
        // Move bullet upward (in game coordinate system, y increases downward)
        y -= SPEED;
    }

    /**
     * Gets the x-coordinate of the bullet.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the bullet.
     *
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the size of the bullet.
     *
     * @return size value
     */
    public int getSize() {
        return SIZE;
    }
}