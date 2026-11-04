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
    private static final int MAX_HEALTH = 10;

    /**
     * Constructor initializes a tank with given position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return newly created bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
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
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
}