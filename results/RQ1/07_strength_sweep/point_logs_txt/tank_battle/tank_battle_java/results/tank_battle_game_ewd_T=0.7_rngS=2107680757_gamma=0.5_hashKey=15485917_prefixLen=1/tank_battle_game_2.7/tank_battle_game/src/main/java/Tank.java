/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor for the Tank class.
     * Initializes a tank at the specified position with default health.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * This method updates the tank's position.
     */
    public void move() {
        // In a more complex implementation, this would handle direction changes
        // For now, we just move the tank forward
        this.x += MOVE_DISTANCE;
        this.y += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * This method creates and returns a new bullet in the tank's current direction.
     *
     * @return a new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // In a more complex implementation, this would consider direction and firing rate
        // For now, we create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x-coordinate of the tank.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the tank.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
}