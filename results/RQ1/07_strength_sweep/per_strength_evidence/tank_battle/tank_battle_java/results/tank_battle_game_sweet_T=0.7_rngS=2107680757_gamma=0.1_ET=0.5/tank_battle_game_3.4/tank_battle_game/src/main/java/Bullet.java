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
     * Moves the bullet forward based on its current direction.
     * This is a simplified implementation that moves the bullet upward.
     */
    public void move() {
        // Simple movement logic - move upward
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
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bullet.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Checks if the bullet is currently active.
     *
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Deactivates the bullet.
     * This is called when the bullet hits something or goes off-screen.
     */
    public void deactivate() {
        this.active = false;
    }
}