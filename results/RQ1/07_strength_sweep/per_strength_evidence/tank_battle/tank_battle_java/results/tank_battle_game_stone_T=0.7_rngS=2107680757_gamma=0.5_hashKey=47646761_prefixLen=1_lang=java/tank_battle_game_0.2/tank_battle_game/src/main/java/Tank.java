/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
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
     * @param x initial x position
     * @param y initial y position
     * @param health initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Default constructor for the Tank class.
     * Initializes tank at position (0, 0) with default health.
     */
    public Tank() {
        this(0, 0, DEFAULT_HEALTH);
    }

    /**
     * Moves the tank up.
     */
    public void moveUp() {
        this.y -= SPEED;
    }

    /**
     * Moves the tank down.
     */
    public void moveDown() {
        this.y += SPEED;
    }

    /**
     * Moves the tank left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Moves the tank right.
     */
    public void moveRight() {
        this.x += SPEED;
    }

    /**
     * Moves the tank based on direction.
     * This method can be extended to support different movement patterns.
     */
    public void move() {
        // For simplicity, we'll just move in a fixed pattern
        // In a real implementation, this might take input parameters
        moveRight();
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x position of the tank.
     * 
     * @return x position
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y position of the tank.
     * 
     * @return y position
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

    /**
     * Sets the health of the tank.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Reduces tank health when hit.
     * 
     * @param damage amount of damage taken
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}