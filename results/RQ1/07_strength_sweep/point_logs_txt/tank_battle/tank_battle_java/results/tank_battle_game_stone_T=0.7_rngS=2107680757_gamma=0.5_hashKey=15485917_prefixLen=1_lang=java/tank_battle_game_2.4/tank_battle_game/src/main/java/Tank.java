/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int INITIAL_HEALTH = 100;

    /**
     * Constructor to initialize a tank at a given position.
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
     * Move the tank in the current direction.
     * This is a simplified implementation that moves the tank forward.
     */
    public void move() {
        // Simplified movement logic - moves tank forward
        this.y += SPEED;
    }

    /**
     * Fire a bullet from the tank.
     * Returns a new bullet if successful, otherwise returns null.
     *
     * @return Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simplified firing logic - creates a bullet at tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Get the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }
}