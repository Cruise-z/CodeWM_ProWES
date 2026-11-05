/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor for the Tank class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param health initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Default constructor for the Tank class.
     * Initializes tank with default values.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Move the tank up.
     */
    public void moveUp() {
        this.y -= SPEED;
    }

    /**
     * Move the tank down.
     */
    public void moveDown() {
        this.y += SPEED;
    }

    /**
     * Move the tank left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Move the tank right.
     */
    public void moveRight() {
        this.x += SPEED;
    }

    /**
     * Move the tank based on current direction.
     * This is a simplified movement method.
     */
    public void move() {
        // In a more complex implementation, this would handle direction and movement logic
        // For now, we'll just move in a fixed pattern or based on input
        // This method can be overridden or extended in subclasses
    }

    /**
     * Fire a bullet from the tank.
     *
     * @return Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // In a more complete implementation, this would create a bullet at the tank's position
        // with appropriate velocity and direction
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
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Set the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Check if the tank is alive (health > 0).
     *
     * @return true if tank is alive, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }
}