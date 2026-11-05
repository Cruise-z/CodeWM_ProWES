/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;

    /**
     * Constructor for the Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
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
        // Move bullet upward
        y -= SPEED;
    }

    /**
     * Gets the current x position of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the bullet.
     *
     * @return bullet width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bullet.
     *
     * @return bullet height
     */
    public int getHeight() {
        return HEIGHT;
    }
}