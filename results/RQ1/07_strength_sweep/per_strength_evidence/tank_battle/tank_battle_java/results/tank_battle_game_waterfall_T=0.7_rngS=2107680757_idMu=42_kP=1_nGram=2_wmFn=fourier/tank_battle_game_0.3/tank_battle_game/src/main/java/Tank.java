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
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor to initialize a tank with specified position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Default constructor that creates a tank at position (0,0) with default health.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank up by its speed.
     */
    public void moveUp() {
        this.y -= SPEED;
    }

    /**
     * Moves the tank down by its speed.
     */
    public void moveDown() {
        this.y += SPEED;
    }

    /**
     * Moves the tank left by its speed.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Moves the tank right by its speed.
     */
    public void moveRight() {
        this.x += SPEED;
    }

    /**
     * Moves the tank in the specified direction.
     *
     * @param direction the direction to move ('up', 'down', 'left', 'right')
     */
    public void move(String direction) {
        switch (direction.toLowerCase()) {
            case "up":
                moveUp();
                break;
            case "down":
                moveDown();
                break;
            case "left":
                moveLeft();
                break;
            case "right":
                moveRight();
                break;
            default:
                // Invalid direction, do nothing
                break;
        }
    }

    /**
     * Moves the tank based on current coordinates.
     * This method can be extended to include boundary checking or other logic.
     */
    public void move() {
        // Placeholder for more complex movement logic
        // Currently just moves in a fixed pattern or can be overridden
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we're creating a bullet at the tank's position
        // In a real implementation, this might depend on tank orientation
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

    /**
     * Sets the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}