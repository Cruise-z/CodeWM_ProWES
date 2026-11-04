/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;
    private static final int BULLET_SPEED = 20;

    /**
     * Constructor initializes a bullet at default position.
     */
    public Bullet() {
        this(DEFAULT_X, DEFAULT_Y);
    }

    /**
     * Constructor initializes a bullet at specified position.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward.
     * In a real implementation, this would contain movement logic.
     */
    public void move() {
        // Simple movement logic - move upward by bullet speed units
        y -= BULLET_SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}