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
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank at the specified position with default health.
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
     * Moves the tank one step in the current direction.
     * In a real implementation, this would consider direction and map boundaries.
     */
    public void move() {
        // Simple movement - move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet instance or null if no bullet can be fired.
     *
     * @return Bullet instance or null
     */
    public Bullet fire() {
        // For simplicity, we'll create a bullet at the tank's position
        // In a more complex implementation, this would consider tank direction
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
     * Reduces tank health when hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Checks if the tank is still alive.
     *
     * @return true if tank has health greater than zero, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }
}