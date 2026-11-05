/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default values
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor to initialize a tank at a given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Move the tank in the current direction.
     * This implementation moves the tank right by default.
     */
    public void move() {
        // Move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fire a bullet from the tank.
     * The bullet is fired in the direction the tank is facing.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    // Getters for tank properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    /**
     * Reduce tank health when hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}