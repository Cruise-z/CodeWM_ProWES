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
     * Constructor for the Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.active = true;
    }

    /**
     * Moves the bullet forward based on its current direction.
     * This implementation moves the bullet upward (negative y direction).
     */
    public void move() {
        // Move bullet upward
        y -= SPEED;
        
        // Deactivate bullet if it goes off-screen
        if (y < 0) {
            active = false;
        }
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
     * Checks if the bullet is still active (not destroyed or off-screen).
     *
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Deactivates the bullet.
     * This marks the bullet as destroyed so it won't be processed further.
     */
    public void deactivate() {
        this.active = false;
    }
}