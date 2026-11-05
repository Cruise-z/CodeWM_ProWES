/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;
    private static final int BULLET_SPEED = 5;

    /**
     * Constructor for the Bullet class.
     * Initializes a bullet with specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Default constructor for the Bullet class.
     * Initializes a bullet at default position.
     */
    public Bullet() {
        this(DEFAULT_X, DEFAULT_Y);
    }

    /**
     * Moves the bullet forward.
     * In a real implementation, this would update the bullet's position based on its direction.
     */
    public void move() {
        // Simple movement logic - move bullet upwards (negative y direction)
        this.y -= BULLET_SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Sets the x coordinate of the bullet.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Sets the y coordinate of the bullet.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}