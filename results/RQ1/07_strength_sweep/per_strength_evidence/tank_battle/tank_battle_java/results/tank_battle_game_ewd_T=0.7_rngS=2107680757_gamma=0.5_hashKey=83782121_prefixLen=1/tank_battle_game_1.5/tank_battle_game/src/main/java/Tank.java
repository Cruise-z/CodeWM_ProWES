/**
 * Tank class represents a tank entity in the game.
 * This class implements tank movement and firing functionality.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor for Tank class.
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
     * Default constructor for Tank class with default values.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank in the game world.
     * This method updates the tank's position.
     */
    public void move() {
        // Example movement logic - in a real game this would be more complex
        // For now, we'll just move the tank by its speed
        this.x += SPEED;
        this.y += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * This method creates and returns a new bullet instance.
     *
     * @return a new Bullet instance fired from this tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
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
     * @return health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}