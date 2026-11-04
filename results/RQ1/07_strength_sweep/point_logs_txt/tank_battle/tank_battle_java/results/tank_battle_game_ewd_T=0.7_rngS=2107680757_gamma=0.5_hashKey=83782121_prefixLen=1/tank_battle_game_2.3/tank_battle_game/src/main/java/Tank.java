/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor initializes a tank with given position.
     *
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank based on its current direction.
     * In this simplified implementation, it moves right.
     */
    public void move() {
        // Simplified movement - move right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * Returns null if no bullet can be fired (e.g., cooldown).
     *
     * @return A new Bullet object or null if cannot fire
     */
    public Bullet fire() {
        // Simplified firing - create bullet at tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return Health value
     */
    public int getHealth() {
        return health;
    }
}