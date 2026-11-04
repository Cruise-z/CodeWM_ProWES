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
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor for Tank class.
     *
     * @param x      Initial x coordinate of the tank
     * @param y      Initial y coordinate of the tank
     * @param health Initial health of the tank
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
     * Moves the tank up by its speed.
     */
    public void moveUp() {
        y -= SPEED;
    }

    /**
     * Moves the tank down by its speed.
     */
    public void moveDown() {
        y += SPEED;
    }

    /**
     * Moves the tank left by its speed.
     */
    public void moveLeft() {
        x -= SPEED;
    }

    /**
     * Moves the tank right by its speed.
     */
    public void moveRight() {
        x += SPEED;
    }

    /**
     * Moves the tank based on direction.
     * This method can be extended to support more complex movement logic.
     */
    public void move() {
        // For simplicity, we're just calling moveUp here
        // In a full implementation, this could handle direction input
        moveUp();
    }

    /**
     * Fires a bullet from the tank.
     *
     * @return Bullet object fired from the tank, or null if no bullet can be fired
     */
    public Bullet fire() {
        // For simplicity, we're creating a bullet at current position
        // In a full implementation, this might depend on direction and other factors
        return new Bullet(x, y);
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
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}