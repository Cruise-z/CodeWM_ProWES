/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and basic properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int damage;
    private static final int SPEED = 10;
    private static final int SIZE = 5;

    /**
     * Constructor for Bullet class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param damage damage points dealt by this bullet
     */
    public Bullet(int x, int y, int damage) {
        this.x = x;
        this.y = y;
        this.damage = damage;
    }

    /**
     * Moves the bullet forward.
     * This is a simplified implementation - in a real game this would
     * likely involve velocity vectors and more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move right
        x += SPEED;
    }

    /**
     * Gets the bullet's current x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the bullet's current y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the bullet's damage points.
     *
     * @return damage points
     */
    public int getDamage() {
        return damage;
    }
}