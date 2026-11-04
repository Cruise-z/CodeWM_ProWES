/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;

    /**
     * Constructor initializes a tank with specified position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right, then down, then left, then up
        x += SPEED;
        
        // Reset position when reaching the right boundary
        if (x > 800) {
            x = 0;
            y += SPEED;
        }
        
        // Reset position when reaching the bottom boundary
        if (y > 600) {
            y = 0;
        }
    }

    /**
     * Fires a bullet from the tank.
     * This creates and returns a new bullet object.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health new health points
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Gets the width of the tank.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the tank.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
}