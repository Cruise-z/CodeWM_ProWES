/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int SIZE = 30;

    /**
     * Constructor for Tank class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation - in a real game this would
     * likely involve input handling and more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move right
        x += SPEED;
    }

    /**
     * Makes the tank fire a bullet.
     *
     * @return Bullet object fired by the tank
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(x + SIZE, y + SIZE / 2, 10);
    }

    /**
     * Gets the tank's current x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the tank's current y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the tank's health points.
     *
     * @return health points
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the tank's health points.
     *
     * @param health health points to set
     */
    public void setHealth(int health) {
        this.health = health;
    }
}