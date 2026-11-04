/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;

    /**
     * Constructor for Bullet class.
     *
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upwards.
     */
    public void moveUp() {
        y -= SPEED;
    }

    /**
     * Moves the bullet downwards.
     */
    public void moveDown() {
        y += SPEED;
    }

    /**
     * Moves the bullet to the left.
     */
    public void moveLeft() {
        x -= SPEED;
    }

    /**
     * Moves the bullet to the right.
     */
    public void moveRight() {
        x += SPEED;
    }

    /**
     * Moves the bullet based on direction.
     * This method can be extended to support different movement strategies.
     */
    public void move() {
        // Placeholder for more complex movement logic
        // Currently moves upward
        moveUp();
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
     * Sets the x coordinate of the bullet.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Sets the y coordinate of the bullet.
     *
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}