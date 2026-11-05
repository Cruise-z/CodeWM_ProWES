/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int INITIAL_HEALTH = 100;
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor for Tank class.
     * Initializes tank position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = INITIAL_HEALTH;
    }

    /**
     * Moves the tank based on its current direction.
     * In a simplified implementation, this moves the tank up.
     */
    public void move() {
        // Simplified movement - move up by MOVE_DISTANCE
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return Bullet object or null if firing fails
     */
    public Bullet fire() {
        // Simple firing logic - create bullet at tank's position
        // In a real game, this would depend on tank direction and weapon type
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }
}