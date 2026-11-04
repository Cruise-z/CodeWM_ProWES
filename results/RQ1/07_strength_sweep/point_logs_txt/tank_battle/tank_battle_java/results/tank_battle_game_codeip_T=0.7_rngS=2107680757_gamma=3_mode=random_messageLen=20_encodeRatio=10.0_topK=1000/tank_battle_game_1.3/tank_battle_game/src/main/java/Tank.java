/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_DISTANCE = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor to initialize a tank with given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank in a predefined direction.
     * For simplicity, this implementation moves the tank upward.
     */
    public void move() {
        // Simple movement logic - move upward
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Makes the tank fire a bullet.
     * 
     * @return Bullet object if fired, null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple firing logic - create bullet at current tank position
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
     * Gets the health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
}