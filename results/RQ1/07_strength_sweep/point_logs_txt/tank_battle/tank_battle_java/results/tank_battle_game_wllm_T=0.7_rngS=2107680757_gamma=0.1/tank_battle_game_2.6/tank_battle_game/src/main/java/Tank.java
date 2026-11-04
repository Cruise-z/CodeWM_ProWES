/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int SIZE = 30;

    /**
     * Constructor for the Tank class.
     * Initializes tank position and health.
     *
     * @param x      Initial x-coordinate of the tank
     * @param y      Initial y-coordinate of the tank
     * @param health Initial health of the tank
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank based on its current direction.
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right, then down, then left, then up
        x += SPEED;
        if (x > 770) { // Assuming map width is 800 and tank size is 30
            x = 770;
            y += SPEED;
        }
        if (y > 570) { // Assuming map height is 600 and tank size is 30
            y = 570;
            x -= SPEED;
        }
        if (x < 0) {
            x = 0;
            y -= SPEED;
        }
        if (y < 0) {
            y = 0;
        }
    }

    /**
     * Fires a bullet from the tank.
     * This creates a new bullet at the tank's current position.
     *
     * @return A new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create bullet at tank's position
        return new Bullet(x + SIZE / 2, y + SIZE / 2);
    }

    /**
     * Gets the x-coordinate of the tank.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the tank.
     *
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}