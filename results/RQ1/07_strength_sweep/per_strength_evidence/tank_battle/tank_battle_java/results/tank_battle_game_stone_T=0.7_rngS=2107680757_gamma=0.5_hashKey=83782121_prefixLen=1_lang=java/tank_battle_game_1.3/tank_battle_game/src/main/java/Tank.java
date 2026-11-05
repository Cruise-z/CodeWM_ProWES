/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank with default position.
     */
    public Tank() {
        this(0, 0);
    }

    /**
     * Constructor initializes a tank with specified position.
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
     * In a real implementation, this would handle keyboard input.
     */
    public void move() {
        // For simplicity, move right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fire a bullet from the tank.
     * 
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this would create a bullet at the tank's position
        // For simplicity, we're returning a new bullet at the tank's current position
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