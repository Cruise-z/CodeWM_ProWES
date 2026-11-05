/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 5;
    private static final int BULLET_SIZE = 5;

    /**
     * Constructor to initialize a bullet at a given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward.
     * In a real implementation, this might move in a specific direction,
     * but for simplicity, we'll move it to the right.
     */
    public void move() {
        this.x += SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the size of the bullet.
     *
     * @return bullet size
     */
    public int getSize() {
        return BULLET_SIZE;
    }
}