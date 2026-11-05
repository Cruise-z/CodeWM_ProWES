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
    private boolean active;

    /**
     * Constructor initializes a bullet with specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.active = true;
    }

    /**
     * Moves the bullet forward in its current direction.
     * This implementation moves the bullet upward (negative y direction).
     */
    public void move() {
        // Move bullet upward (in game coordinates, y increases downward)
        y -= SPEED;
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

    /**
     * Checks if the bullet is currently active.
     * An inactive bullet should be removed from the game.
     *
     * @return true if the bullet is active, false otherwise
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Deactivates the bullet.
     * This marks the bullet as inactive so it can be removed from the game.
     */
    public void deactivate() {
        this.active = false;
    }
}